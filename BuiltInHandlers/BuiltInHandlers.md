# Built in Handlers #

One of the best aspects of the Chorus framework is its built in support for testing distributed components and for starting and stopping processes.

These extra features are provided as built-in handler classes  
These handler classes can match steps in your feature files just like your own handler classes do. 

There's nothing special about these - you could implement similar handlers yourself.  
However, in this case the Chorus developers have done some of the heavy lifting for you.

Using the built-in handlers is the same as using your own.  
You need to use the special Chorus keyword `Uses:` to indicate the handlers you want to use. 

e.g.  
 `Uses: Processes`  
or  
 `Uses: Remoting`. 

