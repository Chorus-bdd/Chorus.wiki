#Writing Handlers#

A handler class is a normal Java class which is annotated with the @Handler annotation  
The following handler is named 'Simple Feature'

    import org.chorusbdd.chorus.annotations.Handler;

    @Handler("Simple Feature")
    public class SimpleFeatureHandler {
    ...
    }
    
    
If the name ('Simple Feature') matches a Feature name from you feature files, the Handler will be used for that feature.
 
    Feature: Simple Feature
    
        Scenario: I can run a simple feature
            Given I run a simple step
            ...

        
You can also use the `Uses:` keyword in your feature files to indicate other handler classes which should be used.  
The `Uses:` keyword is a Chorus extension to Gherkin.  
This feature would match steps in 'My Shared Handler', 'Remoting' or, if it exists, the default 'Simple Feature' handler:

    Uses: My Shared Handler
    Uses: Remoting
    
    Feature: Simple Feature
        

### Step methods ###

Handlers classes contains methods annotated with the @Step annotation  
The `@Step` annotation contains text which is matched against the plain English steps in your feature  
The first word of the step, (e.g. Given, Then, When) is stripped before matching:

        #feature file:
        Scenario: I can run a simple feature
            Given I run a simple step
            ...

        #handler class:
        @Step("I run a simple step") 
        public void runAStep() {
            ...do something here
        }

        
The value of the `@Step` annotation can be a simple String, or a regular expression with wildcards:

        @Step("I press the button .*") 
        public void aButtonWasPressed() {
            ...do something here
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
        
        @Step("I add the numbers (\d+) and (.*)") 
        public void addTheNumbers(int number1, int number2) {
            System.out.println("Adding " + number1 + " and " + number2:" + (number1 + number2));
        }
        

### Checking conditions and failing steps ###

If you want to fail a step, simply throw an exception from the step method  
The best way to do test conditions is to use the ChorusAssert or JUnit Assert methods, which throw AssertionError on failure.

        
        @Step("The result is (\d+)") 
        public void checkTheResult(int result) {
            ChorusAssert.assertEquals(result, this.actualResult);
        }
        
        
When testing distributed systems, you often need to allow some time for a condition to be satisfied  
To do this, rather than fail immeditately, you can use PolledAssertion:  
The example below waits for up to 10 seconds for the assertion to pass:
        
        @Step("The result is (\d+)") 
        public void checkTheResult(int result) {
            new PolledAssertion() {
                public void validate() {
                    ChorusAssert.assertEquals(result, this.actualResult);
                }
            }.await(10);
        }
        
By using `PolledAssertion` check() you can also test that a condition passes for a period of time
The below checks the condition passes for five seconds:

        new PolledAssertion() {
            public void validate() {
                ChorusAssert.assertEquals(result, this.actualResult);
            }
        }.check(5);

### Marking steps Pending ###

You can mark a step as pending, indicating that your will implement it properly later
It can be useful to discriminate between 'failing' tests and tests which are awaiting implemention.

        @Step(
            value="The result is (\d+)", 
            pending="I'll implement this later"
        ) 
        public void checkTheResult(int result) {
        }
        
        or you can throw StepPendingException:
        
        @Step("The result is (\d+)") 
        public void checkTheResult(int result) {
            throw new StepPendingException("I'll implement this later");
        }


### Returning results from step methods ###

If you return a value from a step method, this value will be visible in the Chorus interpreter output

        @Step("show the result") 
        public String showTheResult() {
            return "result was " +  this.actualResult;
        }



### Handler Lifecycle ###

Handler classes are usually scoped to a scenario. At the start of each scenario, all relevant handlers are instantiated.  
At the end of the scenario all the handlers are destroyed.  
You can add a `destroy()` method to your handler if you need to do some clean up:

        @Handler("My Feature")
        public class MyFeatureHandler {

            public void destroy() {
                ..do my tidy up logic here
            }
        }


### Accessing interpreter context ###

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
        
### Storing values in ChorusContext ###

You can store values in the ChorusContext during step method.
These values are accessible via the context to subsequent step methods, whether locally or remotely executed:
See also [[Chorus Context|5-ChorusContext]]

        @Step("I read the result") 
        public void readTheResult() {
            System.out.println("Storing the result " + this.actualResult + " in the ChorusContext");
            ChorusContext.getContext().put("result", this.actualResult);
        }
        




    







    


