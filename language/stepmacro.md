#Step Macros#

There are times when you find yourself repeating yourself when writing features

For example, I have a scenario in which I fill in a log in form, entering username, password and clicking the OK button  

    Scenario: I log in using the login form
        Given I click the login button
        And the login dialog is shown
        When I type Nick into the field username
        And I type mypassword into the field password
        And I click the OK button
        Then I am logged in as the user Nick

Logging in is an essential precondition for many other scenarios, so really I'd like to reuse these steps elsewhere   
I could implement a step method for the whole login operation which combines the above steps, e.g.:

    @Step("I log in as user (.*) with password (.*)")
    public void logIn(String user, String password) {
        clickTheLoginButton();
        checkLoginDialogShown();
        setUsername(user);
        setPassword(password);
        clickOK();
        checkLoggedIn(user);       
    }
    
This would solve the problem, but I've had to duplicate the entire step sequence in Java code. If the login process changes
then I will have to change both my scenario steps and also java code for the logIn() step. That solution seems quite ugly.

What I'd like is a way to reuse my login test steps without repeating myself.  
This is where step macros come in. `Step-Macro:` is a Chorus extension to the base Gherkin language.

To express the same thing with a Step Macro I could define a step macro in my .feature file.  
Then I can refer to the macro in a step from my main scenario:

    Scenario: I log in using the login form
        Given I log in as user Nick with password myPassword
        Then I am logged in as the user Nick

    Step-Macro: I log in as user <user> with password <password>
         Given I click the login button
         And the login dialog is shown
         When I type <user> into the field username
         And I type <password> into the field password
         And I click the OK button

When the interpreter parses the feature, it first preparses any Step-Macro definitions.  
Then, before matching a scenario step to my handler class `@Step` methods, it first tries to match the step to any step macros which were defined.

When the interpreter finds a step which matches a step macro it treats the step macro steps as child steps of the main scenario step, and executes each of the child steps in turn.

The step macro can be reused across multiple scenarios.  
Where you want to use a step macro across multiple features, you can place it in a file with the extension `.stepmacro`  
Then you can refer to it from multiple feature files.

    #file: login.stepmacro
    Step-Macro: I log in as user <user> with password <password>
        Given I click the login button
        And the login dialog is shown
        When I type <user> into the field username
        And I type <password> into the field password
        And I click the OK button
         
    #file: login.feature
    Feature: Log In 
    
        Scenario: I log in using the login form
            Given I log in as user Nick with password myPassword
            Then I am logged in as the user Nick
            And the log out link is visible on homepage
        
    #file: accountSummary.feature
    Feature: Account Summary
     
        Scenario: Account summary link is shown when logged in
            Given I am not logged in
            And the account summary link is not visible on homepage
            When I log in as user Nick with password myPassword
            Then the account summary link is visible on homepage
            
            
 
 