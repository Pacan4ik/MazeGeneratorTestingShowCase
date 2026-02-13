package edu.andryxx.cli;


import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.InputStreamReader;

public class StreamIOUserInteraction implements IOUserInteraction, AutoCloseable {
    private static final String PRESS_ENTER_TO_CONTINUE = "Press Enter to continue...";
    private final OutputStream out;
    private final InputStream in;
    private final BufferedReader reader;

    public StreamIOUserInteraction(OutputStream out, InputStream in) {
        this.out = out;
        this.in = in;
        this.reader = new BufferedReader(new InputStreamReader(in));
    }

    @Override
    public void print(String message) {
        try {
            out.write(message.getBytes());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void printLine(String message) {
        try {
            out.write((message + System.lineSeparator()).getBytes());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void printError(String message) {
        try {
            out.write(("Error!\n" + message + System.lineSeparator()).getBytes());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public String readLine() {
        try {
            return reader.readLine();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public String readChar() {
        try {
            return String.valueOf((char) in.read());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void waitForInteraction() {
        waitForEnterKey();
    }

    public void waitForEnterKey() {
        printLine(PRESS_ENTER_TO_CONTINUE);
        try {
            reader.readLine();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void close() throws Exception {
        reader.close();
    }
}
