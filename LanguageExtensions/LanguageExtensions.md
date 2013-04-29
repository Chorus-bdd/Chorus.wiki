#Chorus Language Extensions#

Chorus supports the *standard* BDD Gherkin feature file syntax, made popular by JBehave and Cucumber and other testing frameworks.  
In addition, some Chorus features required an extension to the standard syntax:

Perhaps the simplest of these is the `Uses:` keyword.  
This is Chorus' way of specifying additional `@Handler` classes to implement the steps.  
See [[Writing Handlers||WritingHandlers]] for an example of this

Other language extensions are documented below:

[[Step Macro|StepMacro]]
[[Configurations|Configurations]]