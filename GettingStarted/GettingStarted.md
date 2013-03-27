# Getting Started #

**How do I use Chorus?**

First write tests in plain English (as .feature files according to the standard Gherkin syntax). You then run the Chorus
interpreter and point it at the root directory where your feature files are located, and the interpreter will find all
your test features and try to execute them. To make the tests pass, you need supply some java classes which implement
the logic to run the test steps in your feature files. These classes are called 'Handler' classes, and they are marked
with the `@Handler` annotation.

The Handler classes implement methods which are annotated with the `@Step` annotation. Each `@Step` annotation contains
a regular expression. Each time the interpreter encounters a plain English test step in a feature file, it attempts to match
the step text against the regular expressions defined for the @Step methods. If it a match is found, then the annotated
method will be executed.

[[Simple Example|SimpleExample]]
