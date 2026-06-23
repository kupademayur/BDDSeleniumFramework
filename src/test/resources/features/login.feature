Feature: Login Functionality

@smoke
Scenario Outline: Login Validation

Given User launches application
When User enters username "<username>"
And User enters password "<password>"
And User clicks login button
Then User should see products page

Examples:
| username      | password     |
| standard_user | secret_sauce |


@regression
Scenario: Invalid Login

Given User launches application
When User enters username "locked_out_user"
And User enters password "secret_sauce"
And User clicks login button
Then Login should fail