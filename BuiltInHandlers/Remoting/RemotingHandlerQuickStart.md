Let's pretend we are running a remote component which we want to involve in a Chorus feature.
The component is a user interface which traders user to Buy stocks. We want to remotely click the 'Buy' button as a step in our test feature

**Export Handler classes**

The first thing we need to do is export at least one handler class with a step definition from our remote user interface component:

First create a handler class with a 'click the buy button' step, and export it when the component starts up:

	BuyButtonHandler handler1 = new BuyButtonHandler();
	...
	new ChorusHandlerJmxExporter(handler1, handler2, handler3).export();


The BuyButtonHandler class may look like this:

    @Handler("Buy Button")
    public class ByButtonHandler {
     
        @Step("I click the buy button")
        public void clickBuyButton() {
            ..here write some code to simulate a user clicking the buy button
        }
    }

**Start the JMX management service**

We need to make sure our remote component has the jmx management service enabled when started - this provides the network connectivity. Chorus' exporter will be discoverable as a JMX bean within the jmx container. 
 
This can be done by setting the following system properties when you start the java process:

	java -Dcom.sun.management.jmxremote
	-Dcom.sun.management.jmxremote.ssl=false
	-Dcom.sun.management.jmxremote.authenticate=false
	-Dcom.sun.management.jmxremote.port=${choose_a_port_number}

You also need to set the following system property on your remote component to turn on chorus remoting.  
This would generally be turned *on* in your testing environment, but *off* in production.

	-Dorg.chorusbdd.chorus.jmxexporter.enabled=true


**Calling Remote Steps**

Now at the top of our feature file we need to add the Remoting handler with Chorus' `Uses:` keyword

	Uses: Remoting

	Feature: I can click to buy 
		Given I click the buy button in traderUI
                ...

The 'I click the buy button' step is suffixed with 'in traderUI'

Any step ending `in .*` or `from .*` will be matched by the `Remoting` Handler.  
Here the suffix `in traderUI` tells the Remoting handler that you want to run the step 'I click the buy button' in a remote component named 'traderUI'. 

The remoting handler will then look for a remote component called traderUI, and will attempt to call the exported step which matches the text 'I click the buy button'


**Locating the remote process**

We just need to add a property which will tell Chorus' Remoting Handler where traderUI is running and how to connect to it. 
This is done by adding a properties file next to the feature file, so the Chorus interpreter can find it.
 
So in the same directory as the .feature file add a properties file

For a feature file named `clickbuy.feature`, you would add a `clickbuy.properties` with the contents:

	remoting.traderUI=jmx:myserver:18806

Now for any step with the suffix `in traderUI` the Chorus interpreter will connect to myserver:18806 to find the exported handler


**More about Remoting properites**

For all the supported RemotingHandler properties see [[Remoting Handler Properties|RemotingHandlerProperties]]
If you want to share remoting properties between features, you can name the file `chorus.properties`  



 

 


