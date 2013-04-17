#Writing Handlers#

A handler class is simply a normal Java class which is annotated with the @Handler annotation, and given a handler name

    import org.chorusbdd.chorus.annotations.Handler;

    @Handler("Simple Feature")
    public class SimpleFeatureHandler {
    ...
    }
    
    
If the name ('Simple Feature') matches a Feature name from you feature files, that Handler will automatically get used.
 
    Feature: Simple Feature
    
        Scenario: I can run a simple feature
            Given I run a simple feature
            ...

        
You can also use the `Uses:` keyword in your feature files to indicate which handler classes should be used.  
 The `Uses:` keyword is a Chorus extension to Gherkin.  
 The example below would look for step methods in either 'Simple Feature Handler' or in 'Shared Handler'

    Uses: Shared Handler
    
    Feature: Simple Feature
        
            Scenario: I can run a simple feature
                Given I run a simple feature
                ...


Handlers classes contains methods annotated with the @Step annotation  
The `@Step` annotation contains text which is matched against the steps in your feature
  
        @Handler("Simple Feature")
        public class SimpleFeatureHandler {

            @Step("I run a simple feature") 
            public void runAFeature() {
                ...do something here
            }
        }
        

The value of the `@Step` annotation can be a simple String, or a regular expression:

        @Handler("Calculator")
        public class CalculatorHandler {

            @Step("I press the button .*") 
            public void aButtonWasPressed() {
                ...do something here
            }
        }
        
Where a regular expression is used, you can use capture groups (brackets) in order to pick up variables from the step
For each capture group, you need a matching argument in your step method:

        #feature file:
        Scenario: I press some buttons
            Given I press the button 1
            And I press the button +
        
        #handler class:
        @Handler("Calculator")
        public class CalculatorHandler {

            @Step("I press the button (.*)") 
            public void aButtonWasPressed(String button) {
                System.out.println("You pressed the button " + button);
            }
        }
    
    
Chorus will perform type coercion to covert the captured text values to the correct type
Below both of the step method arguments are ints, so Chorus will convert the values to int:

        @Handler("Calculator")
        public class CalculatorHandler {
        
            @Step("I add the numbers (\d+) and (.*)") 
            public void addTheNumbers(int number1, int number2) {
                System.out.println("Adding " + number1 + " and " + number2:" + (number1 + number2));
            }
        }
        
        
If you want to fail a step, simply throw an exception from the step method
The best way to do test conditions is to use the ChorusAssert or JUnit Assert methods:

        @Handler("Calculator")
        public class CalculatorHandler {
        
            @Step("The result is (\d+)") 
            public void checkTheResult(int result) {
                ChorusAssert.assertEquals(result, this.actualResult);
            }
        }
        
        
When testing distributed systems, you often need to allow some time for a condition to be satisfied
To do this, rather than fail immeditately, you can use PolledAssertion:
The example below waits for up to 10 seconds for the assertion to pass:

        @Handler("Calculator")
        public class CalculatorHandler {
        
            @Step("The result is (\d+)") 
            public void checkTheResult(int result) {
                new PolledAssertion() {
                    public void validate() {
                        ChorusAssert.assertEquals(result, this.actualResult);
                    }
                }.await(10);
            }
        }
        
By using `PolledAssertion` check() you can also test that a condition passes throughout a period of time:

        new PolledAssertion() {
            public void validate() {
                ChorusAssert.assertEquals(result, this.actualResult);
            }
        }.check(5);


There are times when you need access to some extra information from the interpreter in your handler class.
Chorus provides a `ChorusResource` annotation which you can use on a Handler class field
This field will then have its value set at the start of each scenario:

        @Handler("My Feature")
        public class MyFeatureHandler {
        
            @ChorusResource("feature.dir")
            File featureDirectory;   //directory where current feature file lives
            
            @ChorusResource("feature.file")
            File featureFile;        //current feature file
            
            @ChorusResource("feature.token")
            FeatureToken featureToken;      //provides extra metadata about running feature
        }
        
Handler classes are usually scoped to a scenario. At the start of a scenario, all relevant handlers are instantiated.
At the end of the scenario all the handlers are destroyed.
You can add a `destroy()` method to your handler if you need to do some tidy up:

    







    


