#Chorus Language Extensions#

Chorus supports the *standard* BDD Gherkin feature file syntax.  
This is the 'Given, When, Then' format made popular by JBehave and Cucumber frameworks.

Some Chorus features required an extension to the standard syntax.  

##Uses keyword##

Perhaps the most commonly used extension is the `Uses:` keyword.

This is Chorus' way of specifying which `@Handler` classes implement the steps.  
See [[Writing Handlers|WritingHandlers]] for an example of this

##Other extensions##

Other language extensions are documented below:

[[Step Macro|StepMacro]]  
[[Configurations|Configurations]]