The Chorus framework has built in support for 

* [[Testing distributed components|DistributedTestingOverview]] - The `Remoting` Handler
* [[Starting and stopping processes|ProcessesOverview]] - The `Processes` Handler

These capabilities are provided as built-in handler classes  
These handler classes match steps in your feature files, just like your own handler classes. 

Using the built-in handlers is the same as using your own.  
You need to use the Chorus keyword `Uses:` to indicate you want to use the steps in a built in handler. 

e.g.  
 `Uses: Processes`  
or  
 `Uses: Remoting`. 
