# Handler Configuration #

## Properties Files ##

Chorus provides several built in handlers. For example, the `RemotingHandler`  helps you to connect up and test distributed components. The `ProcessesHandler` allows you to start and stop processes during a Chorus test.

These special handlers require some configuration properties. For example, the `RemotingHandler` will need to know the network address and port of the components you are trying to connect to.

Adding these configuration details to the feature file would not be ideal. The feature files are intented to be a plain English description of the system under test - they are not supposed to contain technical details. Instead, Chorus will allow you to place such configuration into properties files.

## Standard form for Chorus Handler properties ##

Chorus properties files contain key value style properties in the following general form:

    (handlerType.)propertyGroup.propertyName=propertyValue

* **handlerType** identifies the handler type by which the property is used, e.g. **remoting** indicates the `RemotingHandler`
* **propertyGroup** may have varying interpretations.
   For the `RemotingHandler` this represents the name of a remote component we want to test
* **propertyName** identifies a property within the propertyGroup.
   e.g. **port** might identify the network port for a remote component

An example of a remoting property might therefore be
`remoting.tradeServer.port=18011`

This property would make the remoting handler attempt to connect to the tradeServer on network port 10811

### Short form ###

The **handlerType** token is only required where the properties file is a general purpose file (e.g. chorus.properties). This file may contain a mixture of properties for different handler types.

In *handler-specific* properties files (e.g. chorus-remoting.properties) you should omit the handlerType token.

## The **default** property group ##

One very useful feature is the ability to set defaults for property values. In chorus this is achieved by defining properties for the predefined propertyGroup named 'default'

Let's imagine my remote components on various servers are going to listen for connections on the same port, port 10811  

I could declare the port property for each of them, e.g.:

* `remoting.tradeServer.port=18011`
* `remoting.pricingServer.port=10811`
* `remoting.salesUI.port=10811`

However, if I have a lot of components that would get boring pretty quickly.
Instead I could simply set the property for the remoting handler's default group:

* `remoting.default.port=10811`

With that set, unless I override it with a component specific property, the port will default to 10811 for all my components.

## Properties File Locations ##

Chorus looks in several locations for shared properties files.
It will look for a chorus.properties file at the top of your test classpath. 
It will also look for chorus.properties files in the same directory as your feature files, and in a /conf subdirectory 

Generally, properties specific to a single feature file should be located in a matching properties file in the same directory
e.g. `myfeature.feature`, `myfeature.properties`

The table below lists possible locations and paths for properties files. 

Where the same property is set in two files, the file with highest precedence will be used according to the table below. This allows you to set defaults at a higher level which are overridden in more specific files.

Some of the property names use the feature name, handler type and feature configuration.  
For the examples below, we will use a feature called *calculator.feature*, the *remoting* handler and *config1*

The short form of properties files omit the handlerType token from the propertyName

### Table of properties file locations: ###

<br/>
<table>
<tr>
  <th>Priority</th>
  <th>Location</th>
  <th>File name</th>
  <th>Short form?</th>
</tr>
<tr>
  <td>1</td>
  <td>top of classpath, applicable to all features</td>
  <td>chorus.properties</td>
  <td>long</td>
</tr>
<tr>
  <td>2</td>
  <td>top of classpath, applicable to all features</td>
  <td>chorus-{handlerType}.properties<br/>example: chorus-remoting.properties</td>
  <td>short</td>
</tr>
<tr>
  <td>3</td>
  <td>In the same directory as the feature file, applicable to all features in that directory</td>
  <td>chorus.properties</td>
  <td>long</td>
</tr>
<tr>
  <td>4</td>
  <td>In the same directory as the feature file, applicable to all features in that directory</td>
  <td>chorus-{handlerType}.properties<br/>example: chorus-remoting.properties</td>
  <td>short</td>
</tr>
<tr>
  <td>5</td>
  <td>In the same directory as the feature file, applicable to feature with matching name</td>
  <td>{featureName}.properties<br/>example: calculator.properties</td>
  <td>long</td>
</tr>
<tr>
  <td>6</td>
  <td>In the same directory as the feature file, applicable to feature with matching name</td>
  <td>{featureName}-{handlerType}.properties<br/>example: calculator-remoting.properties</td>
  <td>short</td>
</tr>
<tr>
  <td>7</td>
  <td>In the same directory as the feature file, applicable to feature with matching name</td>
  <td>{featureName}-{config}.properties<br/>example: calculator-config1.properties</td>
  <td>long</td>
</tr>
<tr>
  <td>8</td>
  <td>In the same directory as the feature file, applicable to feature with matching name</td>
  <td>{featureName}-{handlerType}-{config}.properties<br/>example: calculator-remoting-config1.properties</td>
  <td>short</td>
</tr>
<tr>
  <td>9</td>
  <td>In a /conf subdirectory of the feature file directory, applicable to all feature files in that directory</td>
  <td>chorus.properties</td>
  <td>long</td>
</tr>
<tr>
  <td>10</td>
  <td>In a /conf subdirectory of the feature file directory, applicable to all feature files in that directory</td>
  <td>chorus-{handlerType}.properties<br/>example: chorus-remoting.properties</td>
  <td>short</td>
</tr>
<tr>
  <td>11</td>
  <td>In a /conf subdirectory of the feature file directory, applicable to feature with matching name</td>
  <td>{featureName}.properties<br/>example: calculator.properties</td>
  <td>long</td>
</tr>
<tr>
  <td>12</td>
  <td>In a /conf subdirectory of the feature file directory, applicable to feature with matching name</td>
  <td>{featureName}-{handlerType}.properties<br/>example: calculator-remoting.properties</td>
  <td>short</td>
</tr>
<tr>
  <td>13</td>
  <td>In a /conf subdirectory of the feature file directory, applicable to feature with matching name</td>
  <td>{featureName}-{config}.properties<br/>example: calculator-config1.properties</td>
  <td>long</td>
</tr>
<tr>
  <td>14</td>
  <td>In a /conf subdirectory of the feature file directory, applicable to feature with matching name</td>
  <td>{featureName}-{handlerType}-{config}.properties<br/>example: calculator-remoting-config1.properties</td>
  <td>short</td>
</tr>
</table>
    

