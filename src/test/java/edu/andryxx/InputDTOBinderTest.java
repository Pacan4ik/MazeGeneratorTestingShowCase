package edu.andryxx;

import com.fasterxml.jackson.databind.ObjectMapper;
import edu.andryxx.input.InputDTO;
import edu.andryxx.input.InputDTOBinder;
import jakarta.validation.Validation;
import jakarta.validation.ValidationException;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.hibernate.validator.messageinterpolation.ParameterMessageInterpolator;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.io.IOException;
import java.nio.file.*;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.logging.Level;
import java.util.logging.Logger;

import static org.junit.jupiter.api.Assertions.*;

class InputDTOBinderTest {

    private static InputDTOBinder binder;
    private static Path tempDir;

    @BeforeAll
    static void setUp() throws IOException {
        Logger logger = Logger.getLogger("org.hibernate.validator");
        logger.setLevel(Level.OFF);

        ObjectMapper objectMapper = new ObjectMapper();
        try (ValidatorFactory validatorFactory = Validation.byDefaultProvider()
                .configure()
                .messageInterpolator(new ParameterMessageInterpolator())
                .buildValidatorFactory()) {
            Validator validator = validatorFactory.getValidator();
            binder = new InputDTOBinder(objectMapper, validator);
        }
        tempDir = Files.createTempDirectory("tempDir");
    }

    @AfterAll
    static void deleteTempDir() throws IOException {
        Files.walkFileTree(tempDir, new SimpleFileVisitor<>() {
            @Override
            public FileVisitResult visitFile(Path file, BasicFileAttributes attrs)
                    throws IOException {
                Files.delete(file);
                return FileVisitResult.CONTINUE;
            }

            @Override
            public FileVisitResult postVisitDirectory(Path dir, IOException e)
                    throws IOException {
                if (e == null) {
                    Files.delete(dir);
                    return FileVisitResult.CONTINUE;
                } else {
                    throw e;
                }
            }
        });

    }

    @Test
    void bindFromJsonStringValid() throws IOException {
        //given
        String json = """
                    {
                        "width": 5,
                        "height": 5,
                        "weights": [1, 2, 3],
                        "startPoint": {
                            "x": 1,
                            "y": 1
                        }
                    }
                """;

        //when
        InputDTO inputDTO = binder.bind(json);

        //then
        assertNotNull(inputDTO);
        assertEquals(5, inputDTO.width());
        assertEquals(5, inputDTO.height());
        assertArrayEquals(new int[]{1, 2, 3}, inputDTO.weights());
        assertEquals(1, inputDTO.startPoint().x());
        assertEquals(1, inputDTO.startPoint().y());
    }

    @Test
    void bindFromJsonStringInvalid() {
        //given
        String json = """
                    {
                        "width": -5,
                        "height": 5,
                        "weights": [1, 2, 3],
                        "startPoint": {
                            "x": 1,
                            "y": 1
                        }
                    }
                """;

        //when-then
        assertThrows(ValidationException.class, () -> binder.bind(json));
    }

    @Test
    void bindFromPathValid() throws IOException {
        //given
        Path path = Files.createTempFile("input", ".json");
        Files.writeString(path, """
                    {
                        "width": 5,
                        "height": 5,
                        "weights": [1, 2, 3],
                        "startPoint": {
                            "x": 1,
                            "y": 1
                        }
                    }
                """);
        InputDTO inputDTO = binder.bind(path);
        assertNotNull(inputDTO);
        assertEquals(5, inputDTO.width());
        assertEquals(5, inputDTO.height());
        assertArrayEquals(new int[]{1, 2, 3}, inputDTO.weights());
        assertEquals(1, inputDTO.startPoint().x());
        assertEquals(1, inputDTO.startPoint().y());
    }

    @Test
    void bindFromPathInvalid() throws IOException {
        Path path = Paths.get(tempDir.toString(), "input.json");
        Path file = Files.createFile(path);
        Files.writeString(file, """
                    {
                        "width": -5,
                        "height": 5,
                        "weights": [1, 2, 3],
                        "startPoint": {
                            "x": 1,
                            "y": 1
                        }
                    }
                """);
        assertThrows(ValidationException.class, () -> binder.bind(file));
    }

    @Test
    void bindFromParametersValid() {
        InputDTO inputDTO = binder.bind(5, 5, new int[]{1, 2, 3}, 1, 1);
        assertNotNull(inputDTO);
        assertEquals(5, inputDTO.width());
        assertEquals(5, inputDTO.height());
        assertArrayEquals(new int[]{1, 2, 3}, inputDTO.weights());
        assertEquals(1, inputDTO.startPoint().x());
        assertEquals(1, inputDTO.startPoint().y());
    }

    @Test
    void bindFromParametersInvalid() {
        assertThrows(ValidationException.class,
                () -> binder.bind(-5, 5, new int[]{1, 2, 3}, 1, 1));
    }

    static Arguments[] provideInvalidInputDTOs() {
        return new Arguments[]{
                Arguments.of(new InputDTO(2, 5, new int[]{1, 2, 3}, new InputDTO.StartPoint(1, 1))), // TC6, TC3, TC13
                Arguments.of(new InputDTO(5, 1, new int[]{1, 2, 3}, new InputDTO.StartPoint(1, 1))), // TC1, TC8, TC13
                Arguments.of(new InputDTO(5, 5, new int[]{1, 2, 3}, new InputDTO.StartPoint(0, 0))), // TC1, TC3, TC14
                Arguments.of(new InputDTO(5, 5, new int[]{}, new InputDTO.StartPoint(1, 1)))         // TC1, TC3, TC9, TC13
        };
    }

    @ParameterizedTest
    @MethodSource("provideInvalidInputDTOs")
    void validate_shouldThrowValidationException(InputDTO inputDTO) {
        assertThrows(ValidationException.class, () -> binder.validate(inputDTO));
    }
}
