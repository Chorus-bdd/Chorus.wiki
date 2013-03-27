# Simple Example #

Let's look at a very simple example, which tests a Calculator.

In this example we're just going to test a Calculator class. This is the sort of testing you might do in a JUnit test -
except here we have the advantage of the Gherkin syntax which lets us describe how a Calculator works in plain English.
The actual implementation of the Calculator is entirely independent from our plain English specification.

To make this work you'll just need to create two files:

 1. A feature file, **Calculator.feature** - this contains the plain English test definition.
 2. A java handler class **CalculatorHandler.java** which will execute the steps in the feature.

You'll also need the class **Calculator.java** which we are going to test
You can find the code listing for that at the foot of this page.

First here is the feature file:

    #File: Calculator.feature
    Feature: Calculator
        You should put a description of the feature under test here
        In this test we'll check our Calculator can add two numbers

    Scenario: Add two numbers
        Given I have entered 50 into the calculator
        And I have entered 70 into the calculator
        When I press add
        Then the result should be 120 on the screen

Then the java handler class:

    //File: CalculatorHandler.java
    package org.chorus.example;

    import org.chorusbdd.chorus.annotations.*;
    import org.chorusbdd.chorus.util.assertion.ChorusAssert;

    @Handler("Calculator")
    public class CalculatorHandler {

        private Calculator calc = new Calculator();

        @Step("I have entered ([0-9]*) into the calculator")
        public void enterNumber(Double number) {
            calc.enterNumber(number);
        }

        @Step("I press (.*)")
        public void enterOperator(String operator) {
            if ("add".equalsIgnoreCase(operator)) {
                calc.press(Calculator.Operator.ADD);
            }
            else if ("subtract".equalsIgnoreCase(operator)) {
                calc.press(Calculator.Operator.SUBTRACT);
            }
            else {
                ChorusAssert.fail("Operator not recognised: " + operator);
            }
        }

        @Step("the result should be ([0-9]*).*")
        public void checkCalculation(double expectedResult) {
            ChorusAssert.assertEquals(expectedResult, calc.getResult());
        }
    }


Some things to note about the above:

* The `@Handler("Calculator")` annotation on the class file has the value **Calculator**.  
This matches the feature name (the value after the `Feature:` in the .feature file).  
This is how Chorus determines which Handler class to use when executing your feature.  
(n.b. this default handler is actually optional, you can also share handlers between different features)  

* We are using Chorus' built in `ChorusAssert` utility to make some assertions, this duplicates the API of JUnit Assert, but
if you already have JUnit you may prefer to use that.


## Running the test ##

To run Chrous, you need jdk 1.5 or later.  
First you need to compile the Handler class, and make sure it is in your java classpath, along with chorus-{version}.jar  
Then, assuming your feature file is saved in c:/features, and your handler package is org.chorus.example

`java -cp ${classpath} org.chorusbdd.chorus.Chorus -f c:/features -h org.chorus.example`

The output should be:

    Feature: Calculator

      Scenario: Add two numbers
        Given I have entered 50 into the calculator                          PASSED
        And I have entered 70 into the calculator                            PASSED
        When I press add                                                     PASSED
        Then the result should be 120 on the screen                          PASSED

If the test succeeds (all steps pass) then the java interpreter process will exit with the exit code 0
(otherwise the exit code will be non-zero)


## Other Requirements ##

To get the handler class above to compile, you'll also need the Calculator class which we are testing:

    import java.util.Stack;

    public class Calculator {

        public enum Operator {
            ADD, SUBTRACT, MULTIPLY, DIVIDE
        }

        private Stack<Double> stack = new Stack<Double>();

        private double lastResult = 0;

        public void enterNumber(Double number) {
            stack.push(number);
        }

        public void press(Operator operator) {
            double d2 = stack.pop();
            double d1 = stack.pop();

            switch (operator) {
                case ADD:
                    lastResult = d1 + d2;
                    break;
                case SUBTRACT:
                    lastResult = d1 - d2;
                    break;
                case MULTIPLY:
                    lastResult = d1 * d2;
                    break;
                case DIVIDE:
                    lastResult = d1 / d2;
                    break;
            }
        }

        public double getResult() {
            return lastResult;
        }
    }
