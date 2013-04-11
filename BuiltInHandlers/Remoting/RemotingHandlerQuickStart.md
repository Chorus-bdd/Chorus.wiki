# Remoting Handler Quick Start #

The first thing you need to do is write at least one handler class with some step definitions for your remote component to export. To export them add some code in your component to do the following:

	MyHandler handler1 = new MyHandler();
	...
	new ChorusHandlerJmxExporter(handler1, handler2, handler3).export();


So far so good, the next step is to make sure your component has the jmx management service enabled when you start it. This can be done by setting system properties when you start the java process:


	java -Dcom.sun.management.jmxremote
	-Dcom.sun.management.jmxremote.ssl=false
	-Dcom.sun.management.jmxremote.authenticate=false
	-Dcom.sun.management.jmxremote.port=${choose_a_port_number}


**Enabling Chrous Remoting**

You need to set just one more system property on your remote component to turn on chorus remoting.

	-Dorg.chorusbdd.chorus.jmxexporter.enabled=true


**Calling Remote Steps**

Now in your feature files you can import the Remoting handler

	Uses: Remoting

	Feature: My Feature
		Given I call a step in myComponent

Any step with the suffix ***in myComponent*** tells the Remoting handler that you want to look for the step 'I call a step' in a remote component. We just need to add a properties file which will tell chorus where each component is running. 

So in the same directory as the .feature file add a chorus.properties file:

	remoting.myComponent=jmx:myserver:18806

Now the Chorus interpreter will try to connect to myserver:18806 to find the step handler for any step which has the suffix 'in myComponent'



 

 


