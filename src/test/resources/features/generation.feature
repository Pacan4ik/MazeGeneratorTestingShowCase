Feature: Labyrinth generation
  Как пользователь,
  Я хочу, чтобы система генерировала лабиринт,
  Чтобы я мог использовать его для своих целей (например, для 2D игр).

  Scenario Outline: Generate a maze
    Given I have selected <generator> generator
    And I have entered the parameters
      | width       | 11  |
      | height      | 17  |
      | weights     | [1] |
      | startPointx | 9   |
      | startPointy | 9   |
    When I generate a maze
    Then Maze should be correct
    And Maze should have size 11 x 17
    Examples:
#    Values: PrimAdjacencyListGenerator, PrimAdjacencyMatrixGenerator
      | generator                      |
      | "PrimAdjacencyListGenerator"   |
      | "PrimAdjacencyMatrixGenerator" |


  Scenario Outline: Generate a maze twice with the same parameters
    Given I have selected <generator> generator
    And I have entered the parameters
      | width       | 101           |
      | height      | 107           |
      | weights     | [10, 3, 1, 7] |
      | startPointx | 9             |
      | startPointy | 9             |
    When I generate a maze
    And I generate another maze
    Then Maze should be correct
    And Another maze should be correct
    And Maze should have size 101 x 107
    And Another maze should have size 101 x 107
    And Mazes should be equal
    Examples:
#    Values: PrimAdjacencyListGenerator, PrimAdjacencyMatrixGenerator
      | generator                      |
      | "PrimAdjacencyListGenerator"   |
      | "PrimAdjacencyMatrixGenerator" |

  Scenario: Generating same mazes with different generators
    Given I have entered the parameters
#    Same parameters as in the edu.andryxx.GeneratorsTest.java (shouldReturnsSameGraph)
      | width       | 507                     |
      | height      | 225                     |
      | weights     | [1, 10, 1, 2, 3, 15, 4] |
      | startPointx | 33                      |
      | startPointy | 11                      |
    When I have selected "PrimAdjacencyListGenerator" generator
    And I generate a maze
    And I have selected "PrimAdjacencyMatrixGenerator" generator
    And I generate another maze
    Then Maze should be correct
    And Another maze should be correct
    And Maze should have size 507 x 225
    And Another maze should have size 507 x 225
    And Mazes should be equal

  Scenario Outline: Stress Testing
    Given I selected test sets from the <file>
    And I have selected <generator> generator
    When I start stress testing
    Then I should see the results of stress testing
    Examples:
      | file                                                      | generator                      |
      | "/sets/data_set_eqsize_randomweights_same_start.txt"      | "PrimAdjacencyListGenerator"   |
      | "/sets/data_set_eqsize_randomweights_same_start.txt"      | "PrimAdjacencyMatrixGenerator" |
      | "/sets/dataset_square_eqweights_same_start_size_incr.txt" | "PrimAdjacencyListGenerator"   |
      | "/sets/dataset_square_eqweights_same_start_size_incr.txt" | "PrimAdjacencyMatrixGenerator" |
      | "/sets/data_set_eqsize_eqweigths_random_start.txt"        | "PrimAdjacencyListGenerator"   |
      | "/sets/data_set_eqsize_eqweigths_random_start.txt"        | "PrimAdjacencyMatrixGenerator" |
      | "/sets/data_set_eqarea_randomweigths_same_start.txt"      | "PrimAdjacencyListGenerator"   |
      | "/sets/data_set_eqarea_randomweigths_same_start.txt"      | "PrimAdjacencyMatrixGenerator" |
