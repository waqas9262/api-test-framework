Feature: Get Post

  Scenario: Get post 1 returns expected data
    When I request post 1
    Then the response status is 200
    And the field "id" equals 1
    And the field "userId" equals 1
    And the field "title" is not null