###Import the Processes handler###

Make sure the ProcessesHandler is imported for your feature, with the `Uses: keyword`

    Uses: Processes

    Feature: My Feature


###Configure the processes###

Add a myFeatureName.properties file in the same directory as your .feature file to configure the processes.

e.g. for a feature file myFeatureName.feature add a myFeatureName.properties

In the properties file you can declare the processes you will use in the feature.
You must set a property for the main class of your process as above, other properties are optional

    processes.publisher.mainclass=com.mycom.publisher.Publisher

The new process will use the same JVM and classpath as the chorus interpreter, but you can override these by setting properties.

For a full list of processes properties see [[Processes Properties|ProcessesHandlerProperties]]


###Use the Processes handler step definitions to start and stop processes###

    I start a publisher process named pub1
    ...
    I stop the process named pub1

Separating the process configuration **publisher** from process name **pub1** allows you to start the same config several times under different names.

You don't generally need to stop processes explicitly. Every process started during a feature will be terminated when that feature is completed.

If you need to wait for a process to terminate...

    I wait for the process pub1 to terminate
    or
    I wait for up to 10 seconds for the process pub1 to terminate


###Matching output from processes###

If you set a process stdOutMode or stdErrMode to 'captured' or 'capturedwithlog' then you can match expressions against its output

    #file: myfeature.properties
    processes.myProcess.stdOutMode=captured

    I read the line 'my .* pattern' from the myProcess process
    or
    I read the line 'my .* pattern' from the myProcess process std error
    
    or if you are not expecting a line terminator: 
    I read 'my .* pattern' from the myProcess process
    
###Writing to a process std input###

You can also write input to a process which processes handler has started:

    I write the line 'my text here' to the myProcess process
    or
    I write 'my text no line terminator to be appended' to the myProcess process

###Logging from your processes###

The processes you are starting may write to their standard output and standard error streams. By default any output will be shown in the interpreter's standard out (this is called the 'inline' mode). 

It's generally better to set a log directory, and turn on logging. 
Logging is configured independently for the process std out and error streams, using an output mode. 
Output mode is one of

- inline (the default)
- file (log to a file)
- captured (buffer in chorus for pattern matching)
- capturedwithlog (buffer in chorus and also write output to a log file)

The config below will write the std out of the publisher process process to a log file, and show error output inline
n.b. the log file name will be calculated automatically from the feature and process name

    processes.publisher.stdOutMode=file
    processes.publisher.stdErrMode=inline
    processes.publisher.logDirectory=${user.dir}/test/chorus/logs
    processes.publisher.appendToLogs=false


###Log4j support###

If the ProcessesHandler finds a file called **log4j.xml** in the same directory as your feature file, then it will set the appropriate log4j system property when starting your processes.

    -Dlog4j.configuration=${path to your log4j.xml}

It will also set the following system properties which can be useful in your log4j configuration:

    -Dfeature.dir=${path to your feature directory}
    -Dfeature.process.name=${name of current feature}


###Setting defaults for all your processes###

If you want all your processes to log to the same directory, you could set a default for this. The easiest way is to add a chorus.properties file at the top level on your test classpath. Use the special 'default' configuration group to specify the default property values:

    processes.default.logging=true
    processes.default.logDirectory=${user.dir}/test/chorus/logs

Now all processes will log into the above directory, unless you override them with a configuration specific property.
For full details on chorus properties files see [[Handler Configuration|HandlerConfiguration]]

###Enabling the Remoting Handler###

It's a very common requirement to start a process using the Processes Handler and then call exported steps on it using the Remoting Handler

If you wish to use the Remoting handler to run steps on the processes you are starting, you need to turn the jmx management service on for any processes you start (and have your processes export handler classes). Turn jmx on by setting the jmxport property

    processes.publisher.jmxport=1234

For more details on remoting see [[Remoting Handler Quick Start|RemotingHandlerQuickStart]]


###Other Processes Handler steps###

There are some other standard steps in your processes handler which are sometimes useful:

    I wait for up to ${n} seconds for the process ${name} to terminate


###Starting a process which is not a java process###

You can set the property pathToExexutable to point to a script or native process.
This may be either an absolute path or a path which is relative to the feature file directory


























