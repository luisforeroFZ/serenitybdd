Feature: Add transaction

    Scenario: Add new transaction
        Given Pepito is logged into the application
        |username|password|
        |user|pass|
        When Pepito enters the required information for the new transaction
        |06/06/2002|12000|Hola|
        Then Pepito should see a new transaction in the transaction list with correct details
