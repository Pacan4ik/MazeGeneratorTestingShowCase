package edu.andryxx;

import com.fasterxml.jackson.databind.ObjectMapper;
import edu.andryxx.cli.DefaultMenu;
import edu.andryxx.cli.Menu;
import edu.andryxx.cli.StreamIOUserInteraction;
import edu.andryxx.input.InputDTOBinder;
import edu.andryxx.maze.generators.PrimAdjacencyListGenerator;
import edu.andryxx.maze.generators.PrimAdjacencyMatrixGenerator;
import jakarta.validation.Validation;
import jakarta.validation.ValidatorFactory;
import org.hibernate.validator.messageinterpolation.ParameterMessageInterpolator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.Mockito;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.stream.Stream;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.containsString;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assumptions.assumeFalse;
import static org.junit.jupiter.api.Assumptions.assumeTrue;
import static org.mockito.Mockito.doReturn;

public class AppEquivalencePartitioningTest {
    private Menu mockedMenu;
    private OutputStream out;
    private InputStream in;
    private StreamIOUserInteraction ioUserInteraction;
    private ValidatorFactory factory;

    @BeforeEach
    void setUp() {
        mockedMenu = Mockito.spy(new DefaultMenu());

        doReturn("").when(mockedMenu).getAlgorithmChoiceInfo();
        doReturn("").when(mockedMenu).getMainMenuInfo();
        doReturn("").when(mockedMenu).getInputChoiceInfo();
        doReturn("").when(mockedMenu).getOutputChoiceInfo();

        out = new ByteArrayOutputStream();
        factory = Validation.byDefaultProvider().configure()
                .messageInterpolator(new ParameterMessageInterpolator())
                .buildValidatorFactory();
    }


    // Equivalence partitioning

    //TC 1
    @Test
    @DisplayName("Equivalence partitioning: TC 1")
    void equivalencePartitioningTC1() {
        //given
        // go through the menu
        in = new ByteArrayInputStream("""
                2
                3
                {"width":7,"height":5,"weights": [1, 2, 3],"startPoint":{"x":1,"y":1}}
                3
                1
                4
                1
                5
                """.getBytes());
        App app = new App(
                mockedMenu,
                new StreamIOUserInteraction(out, in),
                new InputDTOBinder(new ObjectMapper(), factory.getValidator()),
                new PrimAdjacencyMatrixGenerator(),
                new PrimAdjacencyListGenerator()
        );

        //when
        app.run();

        //then
        String output = out.toString();

        assumeFalse(output.isEmpty());
        assertFalse(output.contains("Error!"));

        assumeTrue(output.contains("{"));
        assumeTrue(output.contains("}"));

        String outputJson = output.substring(output.indexOf('{'), output.indexOf('}') + 1);
        String expected = """
                {
                  "maze": [
                    [1, 1, 1, 1, 1, 1, 1],
                    [1, 0, 0, 0, 0, 0, 1],
                    [1, 0, 1, 0, 1, 0, 1],
                    [1, 0, 1, 0, 1, 0, 1],
                    [1, 1, 1, 1, 1, 1, 1]
                  ]
                }""";
        assertEquals(expected, outputJson);
    }


    static Stream<String> provideJsonInputs() {
        return Stream.of(
                """
                        {"width":5,"height":2,"weights":[1, 2, 3],"startPoint":{"x":1,"y":1}}""", //TC 2
                """
                        {"width":1,"height":5,"weights":[1, 2, 3],"startPoint":{"x":1,"y":1}}""", //TC 3
                """
                        {"width":5,"height":5,"weights":[1.5, 2, 3],"startPoint":{"x":1,"y":1}}""", //TC 4
                """
                        {"width":5,"height":5,"weights":[1, 2, 3],"startPoint":{"x":0,"y":1}}""", //TC 5
                """
                        {"width":5,"height":5,"weights":[],"startPoint":{"x":1,"y":1}}""" //TC 6
        );
    }

    @ParameterizedTest
    @MethodSource("provideJsonInputs")
    @DisplayName("Equivalence partitioning: TC 2-6")
    void testWithDifferentJsonInputs(String jsonInput) {
        // given
        InputStream in = new ByteArrayInputStream(("""
                                                           2
                                                           3
                                                           """ + jsonInput + """
                                                           3
                                                           1
                                                           4
                                                           1
                                                           5
                                                           """).getBytes());

        App app = new App(
                mockedMenu,
                new StreamIOUserInteraction(out, in),
                new InputDTOBinder(new ObjectMapper(), factory.getValidator()),
                new PrimAdjacencyMatrixGenerator(),
                new PrimAdjacencyListGenerator()
        );

        // when
        app.run();

        // then
        String output = out.toString();

        assumeFalse(output.isEmpty()); //check in/out streams
        assertThat(output, containsString("Error!"));
    }
}
