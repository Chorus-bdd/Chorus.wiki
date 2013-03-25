# Introduction to Chorus #

## Chorus FAQ ##

***What is Chorus?***

Chorus is a Behaviour Driven Development tool written in Java.
In common with the Cucumber project (amongst others) it supports tests written in the Gherkin language.
Chorus is an interpreter for Gherkin, and provides an execution framework for Gherkin-based tests.

***Why not use Cucumber, Cuke4Duke, JCucumber, JBehave or (insert your framework here)?***

Chorus brings several unique features to the party:

1. Built in support for distributed test steps (allow your BDD test steps to span multiple components)
2. Built in support for process control (start or stop processes as part of your test)
3. Support several language extensions to the basic Gherkin syntax

The extensions include:

* 'Configurations' - run the same test more than once with your components in different configurations
* 'Step-Macro' - Group common steps together for reuse within a Scenario

In addition, Chorus is a pure-java solution with zero third party dependencies, which is easy to integrate with java projects.

















