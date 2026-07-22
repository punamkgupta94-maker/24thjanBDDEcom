 Feature: Velocity Ecom Login
# Scenario: user login as an admin
# Given user is on login page
#      When user clicks on admin button
#      And user enters username as "<username>"
#      And user enters password as "<password>"
#      And user clicks on access dashboard button
#       Then user should navigate to access dashboard page

 #     Examples:
  #    | username | password |
  #    | PunamG | Punam@123 |
#      | SnehalK | Sneha@123 |


  Scenario: Sing up users
    Given user is on signup page
    When user enters resgistration details and clicks sign up button

    | FirstName  | LastName  | Email              |
    | Punam      |  Gupta    | punam@gmail,com    |
    | John       | Doe       | john@test.com      |
    | Sam        | Smith     | sam@test.com       |

    Then user registration should successfully done


