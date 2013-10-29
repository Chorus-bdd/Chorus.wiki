**What is Chorus?**

Chorus is a Behaviour Driven Development (BDD) testing framework written in Java.  

It supports 'Plain English' test features in the [Gherkin](https://github.com/cucumber/cucumber/wiki/Gherkin) language made famous by JBehave and Cucumber.

Chorus is ideal for integration testing a system of distributed components.  
This is where the name 'Chorus' comes from - the ability to test distributed components *'in chorus'*. 

**What does Chorus provide?**

* An interpreter for plain English BDD / Gherkin tests 
* A handler for distributed test steps (your test steps can run in a remote process - chorus allows you to export test step handlers and call them over the network)
* A handler for Process control (start or stop processes during your test, match patterns in process output)
* Several useful language extensions to the basic Gherkin syntax (see below)
* Spring integration

**Language extensions:**

* *Step-Macro* - Group steps together and refer to them from different scenarios for reuse (DRY)
* *Configurations* - Run a feature several times in different configurations

Chorus is a pure-java solution with no third-party dependencies, which is easy to integrate with java projects.
It is available under the [[MIT License|http://opensource.org/licenses/MIT]]

























