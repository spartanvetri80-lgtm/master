Feature: verifying OMR branch login module
Scenario Outline: verifying OMR branch login with valid data
 Given  user is on  the OMR branch page
When users enters "<userName>" and "<password>"
And users clicks the login button
Then user should verify success message after login
Examples:
|userName|password|
|spartanvetri80@gmail.com|Vetri183113@|
