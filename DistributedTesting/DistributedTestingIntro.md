
**How does distributed testing work in Chorus?**

Chorus provides several features which make it much easier to test components in a distributed architecture.
In fact, this is where the name Chorus comes from - the ability for multiple components to participate in a test
'in chorus'.

Before you can test all these components, of course they have to be running. So you can either use Chorus' process control
features to start the processes you want to test, or you can test components which are already running in a dedicated
integration testing environment.

Whichever approach you choose, these processes will need to be set up to export @Handler classes, so that the Chorus interpreter
can connect up and remotely discover the @Step methods they export at runtime. (Chorus provides a mechanism to allow you to easily
export handlers using JMX). You can then write features which reference the steps exported by these remote handlers.
When the interpreter runs your features, it will connect to the remote components and attempt to match your Plain English test steps
against the @Step methods they export, and if it finds a match it will remotely execute the step logic.