package edu.andryxx;

import edu.andryxx.cli.StreamIOUserInteraction;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class StreamIOUserInteractionTest {
    private OutputStream out;
    private InputStream in;
    private StreamIOUserInteraction ioUserInteraction;

    @BeforeEach
    void setUp() {
        out = new ByteArrayOutputStream();
        in = new ByteArrayInputStream("Hello\nWorld".getBytes());
        ioUserInteraction = new StreamIOUserInteraction(out, in);
    }

    @Test
    void printWritesMessageToOutputStream() {
        ioUserInteraction.print("Hello");
        assertEquals("Hello", out.toString());
    }

    @Test
    void printLineWritesMessageWithNewLineToOutputStream() {
        ioUserInteraction.printLine("Hello");
        assertEquals("Hello" + System.lineSeparator(), out.toString());
    }

    @Test
    void printErrorWritesErrorMessageToOutputStream() {
        ioUserInteraction.printError("Something went wrong");
        assertEquals("Error!\nSomething went wrong" + System.lineSeparator(), out.toString());
    }

    @Test
    void readLineReadsLineFromInputStream() {
        assertEquals("Hello", ioUserInteraction.readLine());
    }

    @Test
    void readCharReadsCharacterFromInputStream() {
        assertEquals("H", ioUserInteraction.readChar());
    }

    @Test
    void readLineThrowsRuntimeExceptionOnIOException() {
        in = new InputStream() {
            @Override
            public synchronized int read() throws IOException {
                throw new IOException("Test exception");
            }
        };
        ioUserInteraction = new StreamIOUserInteraction(out, in);
        assertThrows(RuntimeException.class, ioUserInteraction::readLine);
    }

    @Test
    void readCharThrowsRuntimeExceptionOnIOException() {
        in = new InputStream() {
            @Override
            public synchronized int read() throws IOException {
                throw new IOException("Test exception");
            }
        };
        ioUserInteraction = new StreamIOUserInteraction(out, in);
        assertThrows(RuntimeException.class, ioUserInteraction::readChar);
    }

    @Test
    void waitForEnterKeyPrintsMessageAndWaitsForEnter() {
        in = new ByteArrayInputStream(System.lineSeparator().getBytes());
        ioUserInteraction = new StreamIOUserInteraction(out, in);
        ioUserInteraction.waitForEnterKey();
        assertEquals("Press Enter to continue..." + System.lineSeparator(), out.toString());
    }

    @Test
    void waitForEnterKeyThrowsRuntimeExceptionOnIOException() {
        in = new InputStream() {
            @Override
            public synchronized int read() throws IOException {
                throw new IOException("Test exception");
            }
        };
        ioUserInteraction = new StreamIOUserInteraction(out, in);
        assertThrows(RuntimeException.class, ioUserInteraction::waitForEnterKey);
    }
}
