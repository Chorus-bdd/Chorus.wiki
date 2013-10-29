**Export Handler classes**

The first thing you need to do is export at least one handler class with some step definitions from your remote component:

	MyHandler handler1 = new MyHandler();
	...
	new ChorusHandlerJmxExporter(handler1, handler2, handler3).export();

**Start the JMX management service**

Make sure your component has the jmx management service enabled when you start - this provides the network connectivity, since Chorus' exporter bean will be discoverable within the jmx container. 
 
This can be done by setting the following system properties when you start the java process:

	java -Dcom.sun.management.jmxremote
	-Dcom.sun.management.jmxremote.ssl=false
	-Dcom.sun.management.jmxremote.authenticate=false
	-Dcom.sun.management.jmxremote.port=${choose_a_port_number}

You need to set one more system property on your remote component to turn on chorus remoting.  
This would generally be turned on in your testing environment, but off in production.

	-Dorg.chorusbdd.chorus.jmxexporter.enabled=true

If you are starting your component locally with Chrous' Processes handler, the above is done for you when you set the handler's jmxport property.

**Calling Remote Steps**

Now in your feature files you can import the Remoting handler with Chorus' `Uses:` keyword

	Uses: Remoting

	Feature: I can click to buy 
		Given I click the buy button in traderUI
                ...

Any step ending `in .*` or `from .*` is matched by the RemotingHandler.  
The suffix `in traderUI` tells the Remoting handler that you want to run the step 'I click the buy button' in a remote component named traderUI. 

We just need to add a property which will tell chorus where traderUI is running.  
So in the same directory as the .feature file add a properties file

For a feature file named `myfeature.feature`, you would add a `myfeature.properties` with the contents:

	remoting.traderUI=jmx:myserver:18806

Now for any step with the suffix `in myComponent` the Chorus interpreter will connect to myserver:18806 to find the exported handler

If you want to share properties between features, you can name the file `chorus.properties`  

For all the supported RemotingHandler properties see [[Remoting Handler Properties|RemotingHandlerProperties]]



 

 


