# Remoting Handler Example #

Let's assume I'm trying to test the control systems on my spacecraft.  
In my spacecraft I have various distributed components which control aspects of the flight. 

Unlike Battlestar Galactica, in this spacecraft all those components are connected to a network! 

Let's see if we can use Chorus to test our spacecraft's response to a Cylon attack.


	Uses: Remoting

	Feature: Cylon Base Ship Attack
	
	    Scenario:  Shields up when Base Ship Detected
		    Given spacecraft is not docked in navigation
		    When I detect a cylon base ship in tactical
		    Then shields go up in weaponsControl
		    
		
This feature involves three of my spacecraft's distributed components:

* navigation (the navigation computer) 
* tactical (which friendly and enemy spacecraft are in my area?) 
* weaponsControl (when negotiation fails..)

Each of the steps will run on a different component

### What do I need to do to set this up? ###

a) Write a NavigationHandler for the navigation process:

	@Handler("Navigation")
	public class NavigationHandler {
		
		@Step("spacecraft is not docked")
		public void undock() {
			... implement method to simuate undocking
		}
	}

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

See [[Remoting Handler Quick Start|RemotingHandlerQuickStart]] to see how to export these handlers from the components

### Some assumptions ###

I'm assuming that the navigation and tactical computers are publishing message feeds which are subscribed by weapons control. Weapons control uses these message feeds to make appropriate strategic responses to given situations (e.g. shields up). So, when `undock()` and `setBaseShipDetected()` are called on the navigation and tactical componentss, this will (temporarily) change the status information published in the feeds, leading the weapons control computer to think the spaceship is now undocked, and under attack. We can then test that shields go up, as expected.

Since these are distributed systems, there are latencies involved. The messages from the navigation and tactical components may take some time to arrive. That's why I have used the `PolledAssertion` in the weapons control step. This polls for a limited period, waiting for the assertion (shields are up) to be satisfied, instead of failing immediately if there is a small delay.

### Getting this to run ###

To get this to run we need to export the handler classes from each of the components, and also create a properties file locally to our .feature file to tell the chorus interpreter how to connect to these remote components.

See [[Remoting Handler Quick Start|RemotingHandlerQuickStart]] for the details of how to do this

   