#Processes Handler Quick Start#


###Import the Processes handler###

Make sure the ProcessesHandler is imported for your feature, with the `Uses: keyword`

    Uses: Processes

    Feature: My Feature


###Use the Processes handler step definitions to start and stop processes###

    I start a publisher process named pub1
    ...
    I stop the process named pub1


You don't generally need to stop processes. Every process started during a feature will be terminated when that feature is completed.


###Configure the processes###

All processes properties are set using the configuration (publisher) in the property key, not the process name (pub1).

Add a chorus.properties file in the same directory as your .feature file to configure the processes.

    processes.publisher.mainclass=com.mycom.publisher.Publisher

You must at least set a property for the main class of your process, as above.

Separating configuration **publisher** from process name **pub1** allows you to start the same config several times under different names. If you want to start the same configration twice during the same feature, you should use a different name.

The new process will pick up the same JVM and classpath as the chorus interpreter, but you can override these by setting properties.

For a full list of processes properties see [[Processes Properties|ProcessesHandlerProperties]]


###Logging from your processes###

The processes you are starting may write to their standard output and standard error streams. By default any output will be shown in the interpreter's standard out. It's generally better to set a log directory, and turn on logging. This will write the output of each process to a log file e.g.:

    processes.publisher.logging=true
    processes.publisher.logDirectory=${user.dir}/test/chorus/logs
    processes.publisher.appendToLogs=false


###Log4j support###

If the ProcessesHandler finds a file called log4j.xml in the same directory as your feature file, then it will set the appropriate log4j system property when starting your processes.

    -Dlog4j.configuration=${path to your log4j.xml}

It will also set the following system properties which can be useful in your log4j configuration:

    -Dfeature.dir=${path to your feature directory}
    -Dfeature.process.name=${name of current feature}


###Setting defaults for all your processes###

If you want all your processes to log to the same directory, you could a default for this. The easiest way is to add a chorus.properties file at the top level on your test classpath. Use the special 'default' configuration group to specify the default property values:

    processes.default.logging=true
    processes.default.logDirectory=${user.dir}/test/chorus/logs

Now all processes will log into the above directory, unless you override them with a configuration specific property.
For full details on chorus properties files see [[Handler Configuration|HandlerConfiguration]]

###Enabling the Remoting Handler###

If you wish to use the Remoting handler to run steps on the processes you are starting, you need to turn the jmx management service on for any processes you start (and have your processes export handler classes). Turn jmx on by setting the jmxport property

    processes.publisher.jmxport=1234

For more details on remoting see [[Remoting Handler Quick Start|RemotingHandlerQuickStart]]


###Other Processes Handler steps###

There are some other standard steps in your processes handler which are sometimes useful:

    I wait for up to ${n} seconds for the process ${name} to terminate


###Starting a process which is not a java process###

It's easiest to define a script which can be called by the feature to do this
The standard process properties are not used in this case.

    I start a process using script 'myscript.bat' named script1


























