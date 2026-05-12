Feature: Mail workflow

  Background:
    Given the mail application is opened
    And the user is logged in

  Scenario Outline: Save draft and send email
    When the user creates an email to default recipient with subject "<subject>" and body "<body>"
    Then the email draft should be visible
    When the user sends the draft email
    Then the draft should disappear
    And the sent email should be visible

    Examples:
      | subject            | body                                                                    |
      | Plain text         | Simple body text                                                        |
      | Long body          | This is a longer body text for verification of draft save and send flow. |
      | Special chars !@#$% | Body with digits 123 and symbols !@#                                    |
