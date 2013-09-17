Chorus is a futuristic test framework, so let's go with a futuristic example..

Let's assume I'm trying to test the systems on a spacecraft.
Various distributed components control aspects of the flight.  
Unlike Battlestar Galactica, all those components are networked! 

Let's see if we can use Chorus to test our spacecraft's battle readiness:

	Uses: Remoting

	Feature: Cylon Base Ship Attack
	
	    Scenario:  Shields up when Base Ship Detected
		    Given spacecraft is not docked in navigation
		    When I detect a cylon base ship in tactical
		    Then shields go up in weaponsControl
		    
		
This feature involves three distributed components:

* the step ending '**in navigation**' will run on the **navigation** component 
* the step ending `**in tactical**' will run on the **tactical** component
* the step ending '**in weaponsControl**' will run on the **weaponsControl** component

To call steps on each of these components we are using the built in Chorus 'Remoting' handler, `Uses: Remoting`

### What do I need to do to make this work? ###

The first thing is to [[write Handler classes|WritingHandlers]] for each component, [[and export them|RemotingHandlerQuickStart]] 

a) Write a NavigationHandler for the navigation process, and export it:

    #File: NavigationHandler.java
	@Handler("Navigation")
	public class NavigationHandler {
		
		@Step("spacecraft is not docked")
		public void undock() {
			... implement method to simulate undocking
		}
	}
	
	#File: Navigation.java
	new ChorusHandlerJMXExporter(new NavigationHandler()).export();
	...

b) Do the same for tactical:

	@Handler("Tactical")
	public class TacticalHandler {

		@Step("I detect a cylon base ship")
		public void setBaseShipDetected() {
			... implement logic to simulate detecting a base ship
		}
	}

c) For weapons control, I'm going to use a `PolledAssertion` to allow up to 10 seconds for the shields to go up. 

	@Hander("WeaponsControl")
	public class WeaponsControlHandler {
	
		@Step("shields go up")
		public void checkSheildsAreUp(){
			new PolledAssertion() {
				public void validate() {
					ChorusAssert.assertTrue(getShieldStatus() == UP);
				}
			}.await(10);
		}
	}

### Getting this to run ###

To get this to run we need to export the handler classes from each of the components, and also create a properties file locally to our .feature file to tell the chorus interpreter how to connect to these remote components.

See [[Remoting Handler Quick Start|RemotingHandlerQuickStart]] for the details of how to do this

What we will end up with is the feature file above (named cylonBaseShipAttack.feature) next to a properties file (cylonBasShipAttack.properties). The properties file contains three properties which tell the Chorus interpreter where to connect to for each of our distributed components:


### Some Architecture Assumptions ###

The Weapons control component is subscribing to message feeds published by the navigation and tactical computers. It uses these message feeds to make appropriate strategic responses to certain situations (e.g. shields up). In my integration testing environment, we can test these responses by sending a message to the navigation and tactical components, and asking them to temporarily change their publications. 

When `undock()` and `setBaseShipDetected()` are called on the navigation and tactical components, this will (temporarily) change the status information published in the feeds. This will lead the weapons control computer to think the spaceship is now undocked, and under attack. We can then test that shields go up, as expected.

Since this is a distributed system using message feeds, there are latencies involved. The messages from the navigation and tactical components may take some time to arrive at weaponsControl. That's why I have used the `PolledAssertion` in the weapons control step. This polls for a limited period, waiting for the assertion (shields are up) to be satisfied, instead of failing immediately if there is a small delay.

   