**What is Chorus?**

Chorus is a Behaviour Driven Development (BDD) testing framework written in Java which is targeted at distributed system testing. 

Chorus supports 'Plain English' test features in the [Gherkin](https://github.com/cucumber/cucumber/wiki/Gherkin) language made famous by JBehave and Cucumber. 

What distinguishes Chorus is the ability to locate and call test steps which are hosted in a remote process. Chorus allows you to export step definitions from a remote component, and have the interpreter locate and call them during a scenario. 

**What does Chorus provide?**

* An interpreter for plain English BDD / Gherkin tests 
* A handler for Remoting / distributed test steps 
* A handler for Process control (start or stop processes during your test, match patterns against their output)
* Several useful language extensions to the basic Gherkin syntax (see below)
* Spring integration

**Gherkin Language extensions:**

* *Step-Macro* - Group steps for reuse and refer to them from different scenarios 
* *Feature-Start and Feature-End* - special sections which perform setup and tear down at feature level
* *Configurations* - Run the same feature with different configuration settings


Chorus is a pure-java solution with no third-party dependencies, which is easy to integrate with java projects.
It is available under the [[MIT License|http://opensource.org/licenses/MIT]]

























