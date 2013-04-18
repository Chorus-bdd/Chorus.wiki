# Processes Handler Properties #

The processes handler allows you to set the following properties for each of your processes

You can also set defaults and override them locally for a specific feature, see [[Handler Configuration|2-HandlerConfiguration]]

These properties can be set in a chorus.properties file in the same directory as your feature file, e.g.:

	processes.myprocess.mainclass=org.myorg.myapp.Main
    processes.myprocess.args=arg1

<table>
<tr>
	<th>Property</th><th>Default</th><th>Description</th>
</tr>
<tr>
	<td>mainclass</td>
	<td>no default, must be set</td>
	<td>The class containing the main method which starts up your component</td>
</tr>
<tr>
	<td>classpath</td>
	<td>defaults to interpreter classpath</td>
	<td>Set the classpath which will be used by your process</td>
</tr>
<tr>
	<td>args</td>
	<td>no default</td>
	<td>Arguments to pass to your processes' main method</td>
</tr>
<tr>
	<td>jvmargs</td>
	<td>no default</td>
	<td>system properties (-D switches) to use when starting the jvm for your process</td>
</tr>
<tr>
	<td>logging</td>
	<td>false</td>
	<td>whether to log process output to log files</td>
</tr>
<tr>
	<td>logDirectory</td>
	<td>no default</td>
	<td>If you turn logging on, use this property to set the log directory</td>
</tr>
<tr>
	<td>appendToLogs</td>
	<td>false</td>
	<td>Whether to append to or overwrite log files each time a process is started</td>
</tr>
<tr>
	<td>createLogDir</td>
	<td>true</td>
	<td>Whether to auto-create the log directory if it does not exist</td>
</tr>
<tr>
	<td>jmxport</td>
	<td>no default</td>
	<td>Port on which to start the jmx management service for your process. This is required when you are using Remoting handler. Setting this property will also cause the system properties which turn on the jmx management service to be set</td>
</tr>
<tr>
	<td>debugport</td>
	<td>no default</td>
	<td>Enable the debugger when starting the jvm and set it up to listen for connections on the port specified</td>
</tr>
<tr>
	<td>terminateWaitTime</td>
	<td>30</td>
	<td>Maximum time to wait for a process to terminate in seconds</td>
</tr>

</table>
