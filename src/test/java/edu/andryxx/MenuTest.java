package edu.andryxx;

import edu.andryxx.cli.DefaultMenu;
import edu.andryxx.cli.Menu;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Objects;
import java.util.function.Supplier;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;

public class MenuTest {
    private static Menu menu;

    @BeforeAll
    static void initMenu() {
        menu = new DefaultMenu();
    }


    @Test
    void shouldGiveInfo() throws URISyntaxException, IOException {
        //given

        //when
        String s = menu.getInfo();

        //then
        String expected = new String(
                Files.readAllBytes(
                        Path.of(Objects.requireNonNull(
                                MenuTest.class.getResource("/info_expected.txt")).toURI())
                )
        );
        Assertions.assertEquals(expected, s);
    }

    static Arguments[] infoMessagesArgs() {
        return new Arguments[]{
                Arguments.of(
                        (Supplier<String>) () -> menu.getInputChoiceInfo(),
                        """
                                Загрузка входных данных:
                                1. Ввести данные вручную
                                2. Загрузить данные из JSON-файла
                                3. Ввести данные в формате JSON
                                """),
                Arguments.of(
                        (Supplier<String>) () -> menu.getOutputChoiceInfo(),
                        """
                                Получение результата:
                                1. Вывод JSON в консоль
                                2. Вывод JSON в файл
                                3. Визуализация
                                4. Рекомендательная информация
                                """),
                Arguments.of(
                        (Supplier<String>) () -> menu.getAlgorithmChoiceInfo(),
                        """
                                Выбор алгоритма:
                                1. Алгоритм Прима (матрица смежности)
                                2. Алгоритм Прима (список смежности)
                                """),
                Arguments.of(
                        (Supplier<String>) () -> menu.getMainMenuInfo(),
                        """
                                1. Получение справки
                                2. Загрузка входных данных
                                3. Выбор алгоритма
                                4. Получение результата
                                5. Выход
                                """)
        };
    }

    @ParameterizedTest
    @MethodSource("infoMessagesArgs")
    void shouldGiveOptionalChoiceInfo(Supplier<String> infoSupplier, String expected) {
        //given

        //when
        String s = infoSupplier.get();

        //then
        assertThat(s, equalTo(expected));
    }

    static Arguments[] inputTypeArgs() {
        return new Arguments[]{
                Arguments.of(1, Menu.InputType.MANUAL),
                Arguments.of(2, Menu.InputType.JSON_FILE),
                Arguments.of(3, Menu.InputType.JSON_STRING)
        };
    }

    @ParameterizedTest
    @MethodSource("inputTypeArgs")
    void shouldReturnInputType(int userChoice, Menu.InputType expected) {
        //given

        //when
        Menu.InputType actual = menu.getInputChoice(userChoice);

        //then
        assertThat(actual, equalTo(expected));
    }

    static Arguments[] algorithmTypeArgs() {
        return new Arguments[]{
                Arguments.of(1, Menu.Algorithm.PRIM_ADJACENCY_MATRIX),
                Arguments.of(2, Menu.Algorithm.PRIM_ADJACENCY_LIST),
        };
    }

    @ParameterizedTest
    @MethodSource("algorithmTypeArgs")
    void shouldReturnAlgorithmType(int userChoice, Menu.Algorithm expected) {
        //given

        //when
        Menu.Algorithm actual = menu.getAlgorithm(userChoice);

        //then
        assertThat(actual, equalTo(expected));
    }

    static Arguments[] outputTypeArgs() {
        return new Arguments[]{
                Arguments.of(1, Menu.OutputType.CONSOLE_JSON),
                Arguments.of(2, Menu.OutputType.JSON_FILE),
                Arguments.of(3, Menu.OutputType.VISUALIZATION),
                Arguments.of(4, Menu.OutputType.RECOMMENDATION)
        };
    }

    @ParameterizedTest
    @MethodSource("outputTypeArgs")
    void shouldReturnOutputType(int userChoice, Menu.OutputType expected) {
        //given

        //when
        Menu.OutputType actual = menu.getOutputChoice(userChoice);

        //then
        assertThat(actual, equalTo(expected));
    }

    static Arguments[] mainMenuChoiceArgs() {
        return new Arguments[]{
                Arguments.of(1, Menu.MenuChoice.INFO),
                Arguments.of(2, Menu.MenuChoice.INPUT),
                Arguments.of(3, Menu.MenuChoice.ALGORITHM),
                Arguments.of(4, Menu.MenuChoice.OUTPUT),
                Arguments.of(5, Menu.MenuChoice.EXIT)
        };
    }

    @ParameterizedTest
    @MethodSource("mainMenuChoiceArgs")
    void shouldReturnMainMenuType(int userChoice, Menu.MenuChoice expected) {
        //given

        //when
        Menu.MenuChoice actual = menu.getMainMenuChoice(userChoice);

        //then
        assertThat(actual, equalTo(expected));
    }



    static Arguments[] illegalChoiceArgs() {
        return new Arguments[]{
                Arguments.of((Executable) () -> menu.getInputChoice(0)),
                Arguments.of((Executable) () -> menu.getInputChoice(4)),
                Arguments.of((Executable) () -> menu.getOutputChoice(0)),
                Arguments.of((Executable) () -> menu.getOutputChoice(5)),
                Arguments.of((Executable) () -> menu.getAlgorithm(0)),
                Arguments.of((Executable) () -> menu.getAlgorithm(3)),
                Arguments.of((Executable) () -> menu.getMainMenuChoice(0)),
                Arguments.of((Executable) () -> menu.getMainMenuChoice(6))
        };
    }


    @ParameterizedTest
    @MethodSource("illegalChoiceArgs")
    void shouldThrowExceptionIllegalArgs(Executable executable) {
        Assertions.assertThrows(IllegalArgumentException.class, executable);
    }
}
