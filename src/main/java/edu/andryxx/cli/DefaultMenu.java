package edu.andryxx.cli;

import java.io.InputStream;
import java.util.Objects;

public class DefaultMenu implements Menu {
    private static final String GLOBAL_INFO;
    public static final String INPUT_CHOICE_INFO = """
            Загрузка входных данных:
            1. Ввести данные вручную
            2. Загрузить данные из JSON-файла
            3. Ввести данные в формате JSON
            """;
    public static final String OUTPUT_CHOICE_INFO = """
            Получение результата:
            1. Вывод JSON в консоль
            2. Вывод JSON в файл
            3. Визуализация
            4. Рекомендательная информация
            """;
    public static final String ALGORITHM_CHOICE_INFO = """
            Выбор алгоритма:
            1. Алгоритм Прима (матрица смежности)
            2. Алгоритм Прима (список смежности)
            """;
    public static final String MAIN_MENU_CHOICE_INFO = """
            1. Получение справки
            2. Загрузка входных данных
            3. Выбор алгоритма
            4. Получение результата
            5. Выход
            """;

    static {
        try (InputStream inputStream = DefaultMenu.class.getResourceAsStream("/info.txt")) {
            GLOBAL_INFO = new String(Objects.requireNonNull(inputStream).readAllBytes());
        } catch (Exception e) {
            throw new RuntimeException("Failed to load info.txt", e);
        }
    }

    @Override
    public String getInfo() {
        return GLOBAL_INFO;
    }

    @Override
    public String getInputChoiceInfo() {
        return INPUT_CHOICE_INFO;
    }

    @Override
    public String getOutputChoiceInfo() {
        return OUTPUT_CHOICE_INFO;
    }

    @Override
    public String getAlgorithmChoiceInfo() {
        return ALGORITHM_CHOICE_INFO;
    }

    @Override
    public String getMainMenuInfo() {
        return MAIN_MENU_CHOICE_INFO;
    }

    @Override
    public InputType getInputChoice(int userChoice) {
        return switch (userChoice) {
            case 1 -> InputType.MANUAL;
            case 2 -> InputType.JSON_FILE;
            case 3 -> InputType.JSON_STRING;
            default -> throw new IllegalArgumentException("Invalid input choice");
        };
    }

    @Override
    public Algorithm getAlgorithm(int userChoice) {
        return switch (userChoice) {
            case 1 -> Algorithm.PRIM_ADJACENCY_MATRIX;
            case 2 -> Algorithm.PRIM_ADJACENCY_LIST;
            default -> throw new IllegalArgumentException("Invalid algorithm choice");
        };
    }

    @Override
    public OutputType getOutputChoice(int userChoice) {
        return switch (userChoice) {
            case 1 -> OutputType.CONSOLE_JSON;
            case 2 -> OutputType.JSON_FILE;
            case 3 -> OutputType.VISUALIZATION;
            case 4 -> OutputType.RECOMMENDATION;
            default -> throw new IllegalArgumentException("Invalid output choice");
        };
    }

    @Override
    public MenuChoice getMainMenuChoice(int userChoice) {
        return switch (userChoice) {
            case 1 -> MenuChoice.INFO;
            case 2 -> MenuChoice.INPUT;
            case 3 -> MenuChoice.ALGORITHM;
            case 4 -> MenuChoice.OUTPUT;
            case 5 -> MenuChoice.EXIT;
            default -> throw new IllegalArgumentException("Invalid main menu choice");
        };
    }
}
