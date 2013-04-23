# Getting Started #

**How do I use Chorus?**

First write test features in plain English (as .feature files [[following the standard Gherkin syntax|https://github.com/cucumber/cucumber/wiki/Gherkin]]). Then [[run the Chorus interpreter|RunningChorus]], pointing it at the directory where your feature files are located. The interpreter will find all your test features and try to execute them. 

To make the features pass, you need supply some java classes which implement the logic to run the test steps in your feature files. These classes are called 'Handler' classes

See [[Writing Handlers|WritingHandlers]] for tips on writing handler classes

This wiki doesn't cover the core Gherkin syntax [[but you can find information here|https://github.com/cucumber/cucumber/wiki/Gherkin]] and on many other websites.

That's enough theory, time for a [[Simple Example|SimpleExample]]
