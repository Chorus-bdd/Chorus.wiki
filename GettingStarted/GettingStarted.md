# Getting Started #

**How do I use Chorus?**

First write test features in plain English (as .feature files [[following the standard Gherkin syntax|https://github.com/cucumber/cucumber/wiki/Gherkin]]). Then run the Chorus interpreter and point it at the root directory where your feature files are located, and the interpreter will find all your test features and try to execute them. 

To make the tests pass, you need supply some java classes which implement the logic to run the test steps in your feature files. These classes are called 'Handler' classes, and they are marked with the `@Handler` annotation.

The Handler classes implement test methods which are annotated with the `@Step` annotation. Each `@Step` annotation contains a Regular Expression. 

(If you are not very familiar with Regular Expressions, essentially a Regular Expression is a search pattern which can match against String values - in this case the String values are the plain English steps in the feature file).

Each time the interpreter encounters a plain English test step in a feature file, it attempts to match the step text against the Regular Expressions associated with the `@Step` methods. If it a match is found, then the annotated method will be executed.

This wiki doesn't cover the core Gherkin syntax [[but you can find information here|https://github.com/cucumber/cucumber/wiki/Gherkin]] and on many other websites.

That's enough theory, time for a [[Simple Example|SimpleExample]]
