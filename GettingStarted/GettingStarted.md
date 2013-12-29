**How do I use Chorus?**

1. Write test features in plain English (as .feature files [[following the standard Gherkin syntax|https://github.com/cucumber/cucumber/wiki/Gherkin]]).
2. [[Run the Chorus interpreter|RunningChorus]], pointing it to your feature files. 

To make the features pass, supply some java classes which implement the test steps in your feature files. These classes are called [['Handler' classes|HandlerClasses]]

You will need to provide your own `Handler` classes to implement your own test steps. 

Chorus also provides some [[Built In Handlers|BuiltInHandlers]]. These built in handlers provide build in support for some common testing requirements such as local process control and remoting.

Enough theory, time for a [[Simple Example|SimpleExample]]
