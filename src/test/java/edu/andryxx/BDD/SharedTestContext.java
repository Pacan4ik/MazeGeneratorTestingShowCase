package edu.andryxx.BDD;

import com.fasterxml.jackson.databind.ObjectMapper;
import edu.andryxx.App;
import edu.andryxx.cli.DefaultMenu;
import edu.andryxx.cli.IOUserInteraction;
import edu.andryxx.cli.StreamIOUserInteraction;
import edu.andryxx.input.InputDTOBinder;
import edu.andryxx.maze.generators.PrimAdjacencyListGenerator;
import edu.andryxx.maze.generators.PrimAdjacencyMatrixGenerator;
import jakarta.validation.Validation;
import jakarta.validation.ValidatorFactory;
import org.hibernate.validator.messageinterpolation.ParameterMessageInterpolator;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PipedInputStream;
import java.io.PipedOutputStream;

public class SharedTestContext {
    public final PipedInputStream pipedInputStream = new PipedInputStream();
    public final PipedOutputStream pipedOutputStream = new PipedOutputStream(pipedInputStream);
    public final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
    public final IOUserInteraction ioUserInteraction = new StreamIOUserInteraction(outputStream, pipedInputStream);
    public final ValidatorFactory validatorFactory = Validation.byDefaultProvider()
            .configure()
            .messageInterpolator(new ParameterMessageInterpolator())
            .buildValidatorFactory();
    public final InputDTOBinder inputDTOBinder = new InputDTOBinder(new ObjectMapper(), validatorFactory.getValidator());
    public final App app;

    public SharedTestContext() throws IOException {
        this.app = new App(
                new DefaultMenu(),
                ioUserInteraction,
                inputDTOBinder,
                new PrimAdjacencyMatrixGenerator(),
                new PrimAdjacencyListGenerator()
        );
        runApp();
    }

    private void runApp() {
        new Thread(app::run).start();
    }

}
