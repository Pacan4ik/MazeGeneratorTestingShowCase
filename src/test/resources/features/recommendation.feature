Feature: Recommendation
  Как пользователь,
  Я хочу, чтобы система рекомендовала мне оптимальные параметры,
  Чтобы я мог получить лучшие результаты генерации.

  Идея: рекомендация параметров на основе текущего созданного лабиринта.

  Scenario: Small maze
    Given I have a small maze
    When I ask for recommendations
    Then I should see recommendations for increasing the maze size

  Scenario: Not enough scales
    Given I entered short weights array
    When I ask for recommendations
    Then I should see recommendations for increasing quantity of the weights

  Scenario: Few branches
    Given I have a maze with too few branches
    When I ask for recommendations
    Then I should see recommendations for changing the weights

  Scenario: Long corridors
    Given I have a maze with too long corridors
    When I ask for recommendations
    Then I should see recommendations for changing the weights or sizes

  Scenario: Few branches and long corridors
    Given I have a maze with too few branches and too long corridors
    When I ask for recommendations
    Then I should see recommendations for changing the weights or sizes
    And I should see recommendations for changing the weights
