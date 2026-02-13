Feature: Input validation
  Как пользователь,
  Я хочу, чтобы система проверяла входные данные,
  Чтобы я мог получить уведомление об ошибках и исправить их до начала генерации.

#  Императивный стиль
  Background:
    Given I select "2" in menu

  Rule: Console input
    Background:
      Given I select "1" in menu

    Scenario Outline: Valid console input
      Given I enter data in console <width> <height> <weights> <startPointx> <startPointy>
      When I am finishing entering data
      Then I should see no error messages
      Examples:
        | width | height | weights     | startPointx | startPointy |
        | 5     | 7      | "[1, 2, 3]" | 1           | 1           |
        | 3     | 3      | "[1]"       | 1           | 1           |
        | 11    | 11     | "[1]"       | 9           | 9           |

    Scenario Outline: Invalid console input
      Given I enter data in console <width> <height> <weights> <startPointx> <startPointy>
      When I am finishing entering data
      Then I should see error messages
      Examples:
        | width | height | weights     | startPointx | startPointy |
        | 4     | 7      | "[1, 2, 3]" | 1           | 1           |
        | 5     | 8      | "[1]"       | 1           | 1           |
        | 11    | 11     | "[1]"       | 9           | 11          |

  Rule: JSON input
    Background:
      Given I select "3" in menu

    Scenario Outline: Valid json input
      Given I entered json <data>
      When I am finishing entering data
      Then I should see no error messages
      Examples:
        | data                                                                                        |
        | "{\"width\": 5, \"height\": 7, \"weights\": [1,2,3], \"startPoint\": {\"x\": 1, \"y\": 1}}" |
        | "{\"width\": 3, \"height\": 3, \"weights\": [1], \"startPoint\": {\"x\": 1, \"y\": 1}}"     |
        | "{\"width\": 11, \"height\": 11, \"weights\": [1], \"startPoint\": {\"x\": 9, \"y\": 9}}"   |

    Scenario Outline: Invalid json input
      Given I entered json <data>
      When I am finishing entering data
      Then I should see error messages
      Examples:
        | data                                                                              |
        | "{\"width\":4,\"height\":7,\"weights\":[1,2,3],\"startPoint\":{\"x\":1,\"y\":1}}" |
        | "{\"width\":5,\"height\":8,\"weights\":[1],\"startPoint\":{\"x\":1,\"y\":1}}"     |
        | "{\"width\":11,\"height\":11,\"weights\":[1],\"startPoint\":{\"x\":9,\"y\":11}}"  |