**How do I use Chorus?**

1. Write test features in plain English (as .feature files [[following the standard Gherkin syntax|https://github.com/cucumber/cucumber/wiki/Gherkin]]).
2. [[Run the Chorus interpreter|RunningChorus]], pointing it at the directory where your feature files are located. 

To make the features pass, supply some java classes which implement the logic to run the test steps in your feature files. These classes are called 'Handler' classes

See [[Writing Handlers|WritingHandlers]] for tips on writing handler classes

You will need to provide handler classes to implement your own test steps, but Chorus also provides some [[Built In Handlers|BuiltInHandlers]] which provide standard steps which help to accomplish some useful things. 

For example, for distributed testing, you can use the Remoting handler. To start and stop processes, you can use steps provided by the Processes handler. 

But you don't have to use these handlers and their capabilities - you can use Chorus without them if you wish, for testing an individual component, or invent your own.

Enough theory, time for a [[Simple Example|SimpleExample]]
