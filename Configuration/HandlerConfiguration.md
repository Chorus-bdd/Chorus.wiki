# Handler Configuration #

Chorus provides several built in handlers, for example the `RemotingHandler` which helps you to connect up and test distributed components
and the `ProcessesHandler` which allows you to start and stop processes during a Chorus test.

These specialised handlers require some configuration properties. For example, the `RemotingHandler` will need to know the network
address and port of the components you are trying to connect to.

Adding these configuration details to the feature file would not be ideal, since the feature files are intented to be a plain English
description of the system under test - they are not supposed to contain technical details. Instead, Chorus will allow you to place such
configuration into properties files.

## Standard form for Chorus properties ##

The properties files which chorus supports contain key value style properties in the following generalised form:

    handlerName.propertyGroup.propertyName=propertyValue

* **handlerName** identifies the handler type which the property is used by, e.g. **remoting** indicates the `RemotingHandler`
* **propertyGroup** may have varying interpretations.
   For the `RemotingHandler` this represents the name of a remote component we want to test
* **propertyName** identifies a property within the propertyGroup.
   e.g. **port** might identify the network port for a remote component

An example of a remoting property might therefore be
`remoting.tradeServer.port=18011`
The remoting handler will attempt to connect to the tradeServer on network port 10811

## The **default** property group ##

One very useful feature is the ability to set defaults for property values. In chorus this is achieved by defining properties
against the predefined propertyGroup named 'default'

In other words, let's imagine that all my remote components are going to listen for connections on the same port, 10811
I could therefore declare the port property for each of them, e.g.:

* `remoting.tradeServer.port=18011`
* `remoting.pricingServer.port=10811`
* `remoting.salesUI.port=10811`

but that would rapidly get boring.
Instead I could simply set the following property in the default group:

* `remoting.default.port=10811`

Now, unless I specify a specific port for one of my components, the port will default to 10811.
Setting a port property for a specific cmponent name will of course override this.

