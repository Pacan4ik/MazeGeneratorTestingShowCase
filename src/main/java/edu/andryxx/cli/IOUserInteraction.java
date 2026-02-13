package edu.andryxx.cli;

public interface IOUserInteraction {
    void print(String message);

    void printLine(String message);

    void printError(String message);

    String readLine();

    String readChar();

    void waitForInteraction();
}
