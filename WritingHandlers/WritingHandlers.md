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
The `@Step` annotation contains text which matches a step in your feature
  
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
        
Where a regular expression is used, you can include capture groups in order to pick up variables from the step
For each capture group, you need a matching argument in your step method:

        @Handler("Calculator")
        public class CalculatorHandler {

            @Step("I press the button (.*)") 
            public void aButtonWasPressed(String button) {
                System.out.println("You pressed the button " + button);
            }
        }
    
    
Chorus will try to convert the type:




    


