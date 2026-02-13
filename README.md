## Целевое приложение

MazeGenerator - генератор лабиринтов, на основе алгоритма Прима.

![app.png](docs/images/app.png)

## Unit тесты

[src\test\java\edu\andryx](src/test/java/edu/andryxx)

## Gherkin сценарии

[src\test\resources\features](src/test/resources/features)

[Steps definitions etc](src/test/java/edu/andryxx/BDD)

## Fuzz тесты

[FuzzCoordianteMapperTest.java](src/test/java/edu/andryxx/FuzzCoordianteMapperTest.java)
[FuzzInputValidationTest.java](src/test/java/edu/andryxx/FuzzInputValidationTest.java)

## Mutation тесты

```shell
mvn org.pitest:pitest-maven:mutationCoverage
```
![pitreportexample.png](docs/images/pitreportexample.png)

## Stress testing

[stress testing scenario](src/test/resources/features/generation.feature)