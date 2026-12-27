
@Advanced
Feature: Advanced Selenium browser interactions

  As an automation engineer
  I want to automate advanced browser interactions
  So that the framework supports complex web applications

  @Actions
  Scenario: Verify mouse hover
    Given the user opens the practice page "hovers"
    When the user hovers over the first user image
    Then the user caption should contain "name: user1"

  @Alerts
  Scenario: Accept a simple JavaScript alert
    Given the user opens the practice page "javascript_alerts"
    When the user opens a simple JavaScript alert
    Then the JavaScript alert text should be "I am a JS Alert"
    When the user accepts the JavaScript alert
    Then the alert result should be "You successfully clicked an alert"

  @Alerts
  Scenario: Accept a confirmation alert
    Given the user opens the practice page "javascript_alerts"
    When the user opens a confirmation alert
    Then the JavaScript alert text should be "I am a JS Confirm"
    When the user accepts the JavaScript alert
    Then the alert result should be "You clicked: Ok"

  @Alerts
  Scenario: Dismiss a confirmation alert
    Given the user opens the practice page "javascript_alerts"
    When the user opens a confirmation alert
    And the user dismisses the JavaScript alert
    Then the alert result should be "You clicked: Cancel"

  @Alerts
  Scenario: Enter text into a prompt alert
    Given the user opens the practice page "javascript_alerts"
    When the user opens a prompt alert
    And the user enters "Selenium Automation" into the prompt and accepts it
    Then the alert result should be "You entered: Selenium Automation"

  @Actions @Alerts
  Scenario: Verify right-click context menu
    Given the user opens the practice page "context_menu"
    When the user right-clicks the context menu
    Then the JavaScript alert text should be "You selected a context menu"
    When the user accepts the JavaScript alert

  @Frames
  Scenario Outline: Verify nested frame content
    Given the user opens the practice page "nested_frames"
    Then the text inside frame "<frameName>" should be "<expectedText>"

    Examples:
      | frameName    | expectedText |
      | frame-left   | LEFT         |
      | frame-middle | MIDDLE       |
      | frame-right  | RIGHT        |
      | frame-bottom | BOTTOM       |

  @Windows
  Scenario: Switch between browser windows
    Given the user opens the practice page "windows"
    Then there should be 1 browser windows
    When the user opens and switches to a new window
    Then there should be 2 browser windows
    And the practice page heading should be "New Window"
    When the user closes the child window
    Then there should be 1 browser windows
    And the practice page heading should be "Opening a new window"

  @FileUpload
  Scenario: Upload a text file
    Given the user opens the practice page "upload"
    When the user uploads the sample test file
    Then the practice page heading should be "File Uploaded!"
    And the uploaded file name should be "sample-upload.txt"

  @WebTables
  Scenario: Verify table dimensions
    Given the user opens the practice page "tables"
    Then the web table should contain 4 rows
    And the web table should contain 6 columns

  @WebTables
  Scenario Outline: Retrieve customer details from a web table
    Given the user opens the practice page "tables"
    Then for table column "Last Name" with value "<lastName>" the "<column>" should be "<expectedValue>"

    Examples:
      | lastName | column     | expectedValue    |
      | Smith    | First Name | John             |
      | Bach     | Email      | fbach@yahoo.com  |
      | Doe      | Due        | $100.00          |

  @Synchronization
  Scenario Outline: Verify dynamically loaded elements
    Given the user opens the practice page "<pagePath>"
    When the user starts dynamic loading
    Then the dynamically loaded text should be "Hello World!"

    Examples:
      | pagePath          |
      | dynamic_loading/1 |
      | dynamic_loading/2 |

  @Actions
  Scenario: Verify keyboard Enter key
    Given the user opens the practice page "key_presses"
    When the user presses the Enter key
    Then the keyboard result should be "You entered: ENTER"

  @Actions @DragAndDrop @Experimental
  Scenario: Verify drag and drop
    Given the user opens the practice page "drag_and_drop"
    When the user drags column A onto column B
    Then the first column heading should be "B"

  @ShadowDOM @Experimental
  Scenario: Retrieve content from a shadow root
    Given the user opens the practice page "shadowdom"
    Then the shadow paragraph should contain "My default text"
