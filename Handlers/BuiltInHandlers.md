The Chorus framework has built in support for 

* [[Testing distributed components|DistributedTestingOverview]] - The `Remoting` Handler
* [[Starting and stopping processes|ProcessesOverview]] - The `Processes` Handler
* [[Manipulate a map of variables within each Scenario|ChorusContextHandler]] - The `ChorusContext` handler
* [[Timing and sleeping|TimersHandler]] - The `Timers` Handler

These capabilities are provided as built-in [[handler classes|HandlerClasses]]  
These handler classes match steps in your feature files, just like your own handler classes. 

You need to use the Chorus keyword `Uses:` to indicate you want to use the steps in a built in handler, just as you 
would with your own handler classes.

e.g.  

    Uses: Processes`  
    Uses: Remoting 
    
    Feature: My feature using both processes and remoting
    
    Scenario: Scenario one
    
    