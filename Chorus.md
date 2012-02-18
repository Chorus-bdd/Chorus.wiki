# Overview

Chorus is a pure Java implementation of an integration testing framework, motivated by Behaviour Driven Development (BDD) techniques. It has been inspired by Cucumber and its BDD language Gherkin and is based around the key features found in these. 

[Gherkin](https://github.com/cucumber/cucumber/wiki/Gherkin) is a domain specific language (DSL) for describing test scenarios in a human (i.e. non-geeky) readable language.

Additionally, a primary goal of Chorus has been to facilitate the testing of distributed components. Each step of a chorus test may execute on a different component. For this reason, Chorus is ideally suited to integration testing for complex distributed architectures, and testing collaborations between components.

Chorus has been implemented to provide a highly extensible pure java interpreter for Gherkin. A pure Java solution averts the need to run a complex stack of technologies e.g. (Ruby/JRuby/Cucumber) for testing applications.