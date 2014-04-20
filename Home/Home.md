**What is Chorus?**

Chorus is a Behaviour Driven Development (BDD) testing framework written in Java. It is targeted at distributed system testing, and it allows a team to define plain English tests in which some or all scenario steps are executed in components running remotely over the network. In other words Chorus aims to facilitate 'executable specifications for distributed systems.' 

Chorus supports 'Plain English' test features in the [Gherkin](https://github.com/cucumber/cucumber/wiki/Gherkin) language made famous by JBehave and Cucumber. 

Several extensions to the Gherkin syntax are also supported. These add some extra flexibility for the developer and help to make the framework pragmatic for distributed system testing.

**What does Chorus provide?**

* An interpreter for plain English BDD / Gherkin tests 
* Support for Remoting / distributed test steps 
* Support for Process control (start or stop processes during your test, match patterns against their output)
* Several useful language extensions to the basic Gherkin syntax (see below)
* Spring integration

**Gherkin Language extensions:**

* *Step-Macro* - Group steps together for reuse and refer to them from different scenarios 
* *Feature-Start and Feature-End* - special sections which perform setup and tear down at feature level
* *Configurations* - Run the same feature with different configuration settings


Chorus is a pure-java solution with no third-party dependencies, which is easy to integrate with java projects.
It is available under the [[MIT License|http://opensource.org/licenses/MIT]]

























