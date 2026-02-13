package edu.andryxx;

import com.fasterxml.jackson.databind.ObjectMapper;
import edu.andryxx.cli.DefaultMenu;
import edu.andryxx.cli.StreamIOUserInteraction;
import edu.andryxx.input.InputDTOBinder;
import edu.andryxx.maze.generators.PrimAdjacencyListGenerator;
import edu.andryxx.maze.generators.PrimAdjacencyMatrixGenerator;
import jakarta.validation.Validation;
import org.hibernate.validator.messageinterpolation.ParameterMessageInterpolator;

import java.util.logging.Level;
import java.util.logging.Logger;

public class Main {
    public static void main(String[] args) {
        Logger logger = Logger.getLogger("org.hibernate.validator"); //off unnecessary logs
        logger.setLevel(Level.OFF);

        try (var sioui = new StreamIOUserInteraction(System.out, System.in);
             var factory = Validation.byDefaultProvider().configure()
                     .messageInterpolator(new ParameterMessageInterpolator())
                     .buildValidatorFactory()) {
            App app = new App(
                    new DefaultMenu(),
                    sioui,
                    new InputDTOBinder(new ObjectMapper(), factory.getValidator()),
                    new PrimAdjacencyMatrixGenerator(),
                    new PrimAdjacencyListGenerator()
            );
            app.run();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}