package edu.andryxx.cli;

public interface Menu {
    String getInfo();

    String getInputChoiceInfo();

    String getOutputChoiceInfo();

    String getAlgorithmChoiceInfo();

    String getMainMenuInfo();

    InputType getInputChoice(int userChoice);

    Algorithm getAlgorithm(int userChoice);

    OutputType getOutputChoice(int userChoice);

    MenuChoice getMainMenuChoice(int userChoice);

    enum InputType {
        MANUAL,
        JSON_FILE,
        JSON_STRING
    }

    enum OutputType {
        CONSOLE_JSON,
        JSON_FILE,
        VISUALIZATION,
        RECOMMENDATION
    }

    enum Algorithm {
        PRIM_ADJACENCY_MATRIX,
        PRIM_ADJACENCY_LIST
    }

    enum MenuChoice {
        INFO,
        INPUT,
        ALGORITHM,
        OUTPUT,
        EXIT
    }
}
