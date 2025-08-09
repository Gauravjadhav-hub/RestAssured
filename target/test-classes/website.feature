Feature: Validate Contact Us Page

  #Background: 
    #Given Launch the browser

  Scenario Outline: Validate contact us form submission
    #Given User navigates to the website
    When User clicks on the "Contact Us" link
    And User enters <name> in the name field
    And User enters <subject> in the subject field
    And User enters <email> in the email field
    And User enters <message> in the message field
    And User clicks on the submit button
    Then A confirmation message should be displayed

    Examples: 
      | name   | subject  | email            | message        |
      | Gaurav | Enquiry  | gaurav@email.com | Need more info |
      | Saurabh  | Feedback | saurabh@test.com   | Great website  |
