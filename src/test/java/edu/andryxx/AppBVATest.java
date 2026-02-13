package edu.andryxx;

import com.fasterxml.jackson.databind.ObjectMapper;
import edu.andryxx.cli.DefaultMenu;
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
import org.mockito.Mockito;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.OutputStream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assumptions.assumeFalse;
import static org.junit.jupiter.api.Assumptions.assumeTrue;
import static org.mockito.Mockito.when;

public class AppBVATest {
    private ValidatorFactory factory;
    private OutputStream out;
    private StreamIOUserInteraction mockedIoUserInteraction;
    private PrimAdjacencyMatrixGenerator matrixGenerator;
    private PrimAdjacencyListGenerator listGenerator;
    private ObjectMapper objectMapper;

    @BeforeEach
    void setUp() {
        factory = Validation.byDefaultProvider().configure()
                .messageInterpolator(new ParameterMessageInterpolator())
                .buildValidatorFactory();
        out = new ByteArrayOutputStream();
        mockedIoUserInteraction =
                Mockito.spy(new StreamIOUserInteraction(out, new ByteArrayInputStream(" ".getBytes())));
        objectMapper = new ObjectMapper();
        matrixGenerator = new PrimAdjacencyMatrixGenerator();
        listGenerator = new PrimAdjacencyListGenerator();
    }



    //TC 1
    @Test
    @DisplayName("Test case 1 height = 3")
    void testCase1() {
        //given
        when(mockedIoUserInteraction.readLine())
                .thenReturn("2") //input choice
                .thenReturn("1") //through console
                .thenReturn("7") //width
                .thenReturn("3") //height
                .thenReturn("1") //weights
                .thenReturn("1") //startPoint.x
                .thenReturn("1") //startPoint.y
                .thenReturn("3") //algorithm choice
                .thenReturn("2") //adjacency list
                .thenReturn("4") //output choice
                .thenReturn("1") //json to console
                .thenReturn("5"); //exit


        App app = new App(new DefaultMenu(),
                mockedIoUserInteraction,
                new InputDTOBinder(objectMapper, factory.getValidator()),
                matrixGenerator,
                listGenerator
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
                    [1, 1, 1, 1, 1, 1, 1]
                  ]
                }""";
        assertEquals(expected, outputJson);
    }

    //TC 2
    @Test
    @DisplayName("Test case 2 height = 1")
    void testCase2() {
        //given
        when(mockedIoUserInteraction.readLine())
                .thenReturn("2") //input choice
                .thenReturn("1") //through console
                .thenReturn("7") //width
                .thenReturn("1") //height
                .thenReturn("1") //weights
                .thenReturn("1") //startPoint.x
                .thenReturn("1") //startPoint.y
                .thenReturn("5"); //exit


        App app = new App(new DefaultMenu(),
                mockedIoUserInteraction,
                new InputDTOBinder(objectMapper, factory.getValidator()),
                matrixGenerator,
                listGenerator
        );

        //when
        app.run();
        //then
        String output = out.toString();

        assumeFalse(output.isEmpty());
        assertTrue(output.contains("Error!"));
    }

    //TC 3
    @Test
    @DisplayName("Test case 3 width = 3")
    void testCase3() {
        //given
        when(mockedIoUserInteraction.readLine())
                .thenReturn("2") //input choice
                .thenReturn("1") //through console
                .thenReturn("3") //width
                .thenReturn("7") //height
                .thenReturn("1") //weights
                .thenReturn("1") //startPoint.x
                .thenReturn("1") //startPoint.y
                .thenReturn("3") //algorithm choice
                .thenReturn("2") //adjacency list
                .thenReturn("4") //output choice
                .thenReturn("1") //json to console
                .thenReturn("5"); //exit


        App app = new App(new DefaultMenu(),
                mockedIoUserInteraction,
                new InputDTOBinder(objectMapper, factory.getValidator()),
                matrixGenerator,
                listGenerator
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
                    [1, 1, 1],
                    [1, 0, 1],
                    [1, 0, 1],
                    [1, 0, 1],
                    [1, 0, 1],
                    [1, 0, 1],
                    [1, 1, 1]
                  ]
                }""";
        assertEquals(expected, outputJson);
    }

    //TC 4
    @Test
    @DisplayName("Test case 4 width = 1")
    void testCase4() {
        //given
        when(mockedIoUserInteraction.readLine())
                .thenReturn("2") //input choice
                .thenReturn("1") //through console
                .thenReturn("1") //width
                .thenReturn("7") //height
                .thenReturn("1") //weights
                .thenReturn("1") //startPoint.x
                .thenReturn("1") //startPoint.y
                .thenReturn("5"); //exit


        App app = new App(new DefaultMenu(),
                mockedIoUserInteraction,
                new InputDTOBinder(objectMapper, factory.getValidator()),
                matrixGenerator,
                listGenerator
        );

        //when
        app.run();
        //then
        String output = out.toString();

        assumeFalse(output.isEmpty());
        assertTrue(output.contains("Error!"));
    }

    //TC 5
    @Test
    @DisplayName("Test case 5 startPoint = (1,1)")
    void testCase5() {
        //given
        when(mockedIoUserInteraction.readLine())
                .thenReturn("2") //input choice
                .thenReturn("1") //through console
                .thenReturn("7") //width
                .thenReturn("7") //height
                .thenReturn("1") //weights
                .thenReturn("1") //startPoint.x
                .thenReturn("1") //startPoint.y
                .thenReturn("3") //algorithm choice
                .thenReturn("2") //adjacency list
                .thenReturn("4") //output choice
                .thenReturn("1") //json to console
                .thenReturn("5"); //exit


        App app = new App(new DefaultMenu(),
                mockedIoUserInteraction,
                new InputDTOBinder(objectMapper, factory.getValidator()),
                matrixGenerator,
                listGenerator
        );

        //when
        app.run();
        //then
        String output = out.toString();

        assumeFalse(output.isEmpty());
        assertFalse(output.contains("Error!"));
    }

    //TC 6
    @Test
    @DisplayName("Test case 6 startPoint = (0,0)")
    void testCase6() {
        //given
        when(mockedIoUserInteraction.readLine())
                .thenReturn("2") //input choice
                .thenReturn("1") //through console
                .thenReturn("7") //width
                .thenReturn("7") //height
                .thenReturn("1") //weights
                .thenReturn("0") //startPoint.x
                .thenReturn("0") //startPoint.y
                .thenReturn("5"); //exit


        App app = new App(new DefaultMenu(),
                mockedIoUserInteraction,
                new InputDTOBinder(objectMapper, factory.getValidator()),
                matrixGenerator,
                listGenerator
        );

        //when
        app.run();
        //then
        String output = out.toString();

        assumeFalse(output.isEmpty());
        assertTrue(output.contains("Error!"));
    }

    //TC 7
    @Test
    @DisplayName("Test case 7 startPoint = (1,0)")
    void testCase7() {
        //given
        when(mockedIoUserInteraction.readLine())
                .thenReturn("2") //input choice
                .thenReturn("1") //through console
                .thenReturn("7") //width
                .thenReturn("7") //height
                .thenReturn("1") //weights
                .thenReturn("1") //startPoint.x
                .thenReturn("0") //startPoint.y
                .thenReturn("5"); //exit


        App app = new App(new DefaultMenu(),
                mockedIoUserInteraction,
                new InputDTOBinder(objectMapper, factory.getValidator()),
                matrixGenerator,
                listGenerator
        );

        //when
        app.run();
        //then
        String output = out.toString();

        assumeFalse(output.isEmpty());
        assertTrue(output.contains("Error!"));
    }

    //TC 8
    @Test
    @DisplayName("Test case 8 startPoint = (0,1)")
    void testCase8() {
        //given
        when(mockedIoUserInteraction.readLine())
                .thenReturn("2") //input choice
                .thenReturn("1") //through console
                .thenReturn("7") //width
                .thenReturn("7") //height
                .thenReturn("1") //weights
                .thenReturn("0") //startPoint.x
                .thenReturn("1") //startPoint.y
                .thenReturn("5"); //exit


        App app = new App(new DefaultMenu(),
                mockedIoUserInteraction,
                new InputDTOBinder(objectMapper, factory.getValidator()),
                matrixGenerator,
                listGenerator
        );

        //when
        app.run();
        //then
        String output = out.toString();

        assumeFalse(output.isEmpty());
        assertTrue(output.contains("Error!"));
    }

    //TC 9
    @Test
    @DisplayName("Test case 9 startPoint = (width -2, height - 2)")
    void testCase9() {
        //given
        when(mockedIoUserInteraction.readLine())
                .thenReturn("2") //input choice
                .thenReturn("1") //through console
                .thenReturn("5") //width
                .thenReturn("7") //height
                .thenReturn("1") //weights
                .thenReturn("3") //startPoint.x
                .thenReturn("5") //startPoint.y
                .thenReturn("3") //algorithm choice
                .thenReturn("2") //adjacency list
                .thenReturn("4") //output choice
                .thenReturn("1") //json to console
                .thenReturn("5"); //exit


        App app = new App(new DefaultMenu(),
                mockedIoUserInteraction,
                new InputDTOBinder(objectMapper, factory.getValidator()),
                matrixGenerator,
                listGenerator
        );

        //when
        app.run();
        //then
        String output = out.toString();

        assumeFalse(output.isEmpty());
        assertFalse(output.contains("Error!"));
    }


    //TC 10
    @Test
    @DisplayName("Test case 10 startPoint = (width - 1,1)")
    void testCase10() {
        //given
        when(mockedIoUserInteraction.readLine())
                .thenReturn("2") //input choice
                .thenReturn("1") //through console
                .thenReturn("5") //width
                .thenReturn("7") //height
                .thenReturn("1") //weights
                .thenReturn("4") //startPoint.x
                .thenReturn("1") //startPoint.y
                .thenReturn("5"); //exit


        App app = new App(new DefaultMenu(),
                mockedIoUserInteraction,
                new InputDTOBinder(objectMapper, factory.getValidator()),
                matrixGenerator,
                listGenerator
        );

        //when
        app.run();
        //then
        String output = out.toString();

        assumeFalse(output.isEmpty());
        assertTrue(output.contains("Error!"));
    }

    //TC 11
    @Test
    @DisplayName("Test case 11 startPoint = (1, height -1)")
    void testCase11() {
        //given
        when(mockedIoUserInteraction.readLine())
                .thenReturn("2") //input choice
                .thenReturn("1") //through console
                .thenReturn("5") //width
                .thenReturn("7") //height
                .thenReturn("1") //weights
                .thenReturn("1") //startPoint.x
                .thenReturn("6") //startPoint.y
                .thenReturn("5"); //exit


        App app = new App(new DefaultMenu(),
                mockedIoUserInteraction,
                new InputDTOBinder(objectMapper, factory.getValidator()),
                matrixGenerator,
                listGenerator
        );

        //when
        app.run();
        //then
        String output = out.toString();

        assumeFalse(output.isEmpty());
        assertTrue(output.contains("Error!"));
    }
}

