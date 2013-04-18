# Introduction to Distributed Testing in Chorus #

Usually when you run a test with Chorus, the interpreter will expect to find your `@Handler` classes in its local classpath. This will not work for remote components - in order to have steps executed remotely, it is necessary for the remote components to export `@Handler` classes, and for the Chorus interpreter to connect up at runtime over the network and find them.

Chorus provides a mechanism to allow you to export handlers easily - the class `ChorusHandlerJmxExporter`. This class wraps your Handler classes and exports them as a JMX bean. The Chorus interpreter can then connect up using JMX/IIOP remoting and find all the @Step methods your component exports. You can then write a feature which contains both locally and remotely executed steps. 

See 
[[Remoting Handler Quick Start|RemotingHandlerQuickStart]]
[[Remoting Handler Example|RemotingHandlerExamplesSpaceCraft]]

**ChorusContext**

Another feature which makes Chorus remoting powerful is the `ChorusContext`. ChorusContext is a Map containing state which is propagated to your handler classes (both local and remote) when steps are executed. This means that your local `@Step` methods can set variables in the context which are then available in subsequent steps, no matter whether those steps are executed locally or remotely.

See [[Chorus Context|ChorusContext]] for more details

