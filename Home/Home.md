**What is Chorus?**

Chorus is a Behaviour Driven Development (BDD) testing framework written in Java.  

It supports 'Plain English' test features in the [Gherkin](https://github.com/cucumber/cucumber/wiki/Gherkin) language made famous by JBehave and Cucumber.

Chorus is ideal for integration testing a system of distributed components.  
This is where the name 'Chorus' comes from - the ability to test distributed components *'in chorus'*. 

To make this possible Chorus provides an extensible system of handler classes. For distributed testing, you can use the Remoting handler. To start and stop processes, you can use the Processes handler. But you don't have to use these capabilities - you can also use Chorus standalone if you wish, for testing an individual component.

**What features does Chorus provide?**

* An interpreter for plain English BDD / Gherkin tests 
* A handler for distributed test steps (your test steps can run in a remote process - chorus allows you to export test steps and call them over the network)
* A handler for Process control (start or stop processes during your test, match patterns in process output)
* Several language extensions to the basic Gherkin syntax (see below)
* Spring integration

**Language extensions:**

* *Step-Macro* - Group steps together and refer to them from different scenarios for reuse (DRY)
* *Configurations* - Run a feature several times in different configurations

Chorus is a pure-java solution with no third-party dependencies, which is easy to integrate with java projects.
It is available under the [[MIT License|http://opensource.org/licenses/MIT]]

























