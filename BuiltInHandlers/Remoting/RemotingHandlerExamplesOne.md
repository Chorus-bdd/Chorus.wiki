# Remoting Handler Example #

Let's assume I'm trying to test the control systems on my spacecraft. In my spacecraft I have various distributed components which control aspects of the flight. 

Unlike Battlestar Galactica, in this spacecraft all those components are connected to a network. 

Let's see if we can use Chorus to test our spacecraft's response to an alien attack.


	Uses: Remoting

	Feature: Cylon Base Ship Attack
		Given spacecraft is not docked in navigation
		When I detect a cylon base ship in tactical
		Then shields are up in weaponsControl
		
This feature involves three of my spacecraft's distributed components:

* navigation (the navigation computer) 
* tactical (tells me which friendly and enemy spacecraft are in my area) 
* weaponsControl (for when negotiation fails..)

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
	
		@Step("shields are up") 
		public void checkSheildsAreUp(){
			new PolledAssertion() {
				public void validate() {
					ChorusAssert.assertTrue(getShieldStatus() == UP);
				}
			}.await(10);
		}
	}

### How it all works ###

I'm assuming that the navigation and tactical computers are publishing some sort of feed or stream of messages to weapons control. When `undock()` and `setBaseShipDetected()` are called this will (temporarily) change the status information published in this feed, leading the weapons control computer to think we are now undocked, and under attack.

Since these are distributed systems, there are latencies involved. That's why I have used the `PolledAssertion` in the weapons control step. This polls for a limited period, waiting for the assertions to be satisfied, instead of failing immediately.

### Getting this to run ###

To get this to run we need to export the handler classes from each of the components, and also create a properties file locally to the .feature file to tell the chorus interpreter how to connect to these remote components.

See [Remoting Handler Quick Start|RemotingHandlerQuickStart] for the details of how to do this

   