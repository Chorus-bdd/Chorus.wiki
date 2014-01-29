The [[built in Chorus handlers|BuiltInHandlers]] require some configuration properties. 

Adding these configuration details to the feature file would not be ideal since the feature files are intended to be plain English. Instead, Chorus will allow you to place configuration into properties files.

## Chorus Handler Properties ##

Chorus properties look like this:

    (handlerType.)propertyGroup.propertyName=propertyValue

* **handlerType** identifies the handler type by which the property is used, e.g. **remoting** indicates the `RemotingHandler`
* **propertyGroup** may have varying interpretations.
   For the `RemotingHandler` this represents the name of a remote component we want to test
* **propertyName** identifies a property within the propertyGroup.
   e.g. **port** might identify the network port for a remote component

An example of a remoting property might therefore be
`remoting.tradeServer.port=18011`


## Setting Defaults ##

You can set defaults for property values.  
e.g, if the same value for port is used across three components, without a default it would appear like this:

* `remoting.tradingServer.port=18011`
* `remoting.pricingServer.port=10811`
* `remoting.salesUI.port=10811`

Instead I could simply set the port property for the remoting handler's **default** property group:

* `remoting.default.port=10811`

I can still override that default by setting a value for a specific component  
Put default properties into a properties file which is shared between features, such as chorus.properties


## Properties File Locations ##

Properties for single feature should generally be located in a matching properties file:  
e.g. `myfeature.feature`, `myfeature.properties`
This properties file goes into the same directory as the .feature file, or into a subdirectory named conf

Chorus also looks in several locations for shared properties files:  
It will look for a chorus.properties file at the top of your test classpath. 
It will also look for chorus.properties files in the same directory as your feature files, or in the conf subdirectory

The table below lists all possible locations for properties files. 

Where the same property is set in two files, the value from the file with highest precedence from the table  below will be used.  This allows you to set defaults which are overridden in more specific files.

Typically you may set defaults in the chorus.properties at top level in your classpath, and override them in the properties files local to your features.

### Table of properties file locations, lowest precedence first ###

<br/>
<table>
<tr>
  <th>Precedence</th>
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

##Short form for Properties##

The **handlerType** is only required where a properties file is general-purpose (e.g. (**chorus.properties**). 
Such files may contain a mixture of properties for different handler types.

In *handler-specific* properties files (e.g. **chorus-remoting.properties** or **(featurename)-remoting.propertes**) you can omit the handlerType token.

e.g.

    remoting.tradeServer.port=18011
in a general-purpose properties file becomes:

    tradeServer.port=18011
in a Remoting-handler-specific properties file.
