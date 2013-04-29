# Handler Configuration #

## Properties Files ##

The built in Chorus handlers require some configuration properties. For example, the `RemotingHandler` will need to know the network address and port of the components you are trying to connect to.

Adding these configuration details to the feature file would not be ideal. The feature files are intented to be plain English. Instead, Chorus will allow you to place configuration into properties files.

## Chorus Handler Properties ##

Chorus properties files contain key value style properties in the following form:

    (handlerType.)propertyGroup.propertyName=propertyValue

* **handlerType** identifies the handler type by which the property is used, e.g. **remoting** indicates the `RemotingHandler`
* **propertyGroup** may have varying interpretations.
   For the `RemotingHandler` this represents the name of a remote component we want to test
* **propertyName** identifies a property within the propertyGroup.
   e.g. **port** might identify the network port for a remote component

An example of a remoting property might therefore be
`remoting.tradeServer.port=18011`

This would make the remoting handler attempt to connect to the tradeServer on network port 10811

### Short form for Properties ###

The **handlerType** is only required where a properties file is general-purpose (e.g. (**chorus.properties**). This file may contain a mixture of properties for different handler types.

In *handler-specific* properties files (e.g. **chorus-remoting.properties**) you should omit the handlerType token.

## Setting Defaults ##

You can set defaults for property values.  
To do this, set properties using the predefined propertyGroup named 'default'

Put default properties into a properties file which is shared between features, such as chorus.properties

Let's imagine my components on various servers are going to listen for connections on the same port, port 10811  

I could declare the port property for each of them, e.g.:

* `remoting.tradeServer.port=18011`
* `remoting.pricingServer.port=10811`
* `remoting.salesUI.port=10811`

However, if I have a lot of components that would get boring quickly.
Instead I could simply set the property for the remoting handler's default group:

* `remoting.default.port=10811`

With the default in place, I can still override it by setting a value for a specific component

## Properties File Locations ##

Chorus looks in several locations for properties files:

It will look for a chorus.properties file at the top of your test classpath. 
It will also look for chorus.properties files in the same directory as your feature files.  
Those properties files are shared between all features, and all features in a directory respectively.

However, properties for single feature should generally be located in a matching properties file:  
e.g. `myfeature.feature`, `myfeature.properties`
This properties file goes into the same directory as the .feature file

The table below lists all possible locations and paths for properties files. 

Where the same property is set in two files, the file with highest precedence below will be used.  
This allows you to set defaults at a high level which are overridden in more specific files.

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
    

