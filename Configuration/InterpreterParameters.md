# Interpreter Parameters #

When running the chorus interpreter, the following switches/parameters are supported
Each parameter or switch also has a System property equivalent

The only properties which are mandatory are

* feature paths (filesystem paths to your feature files) and
* handler packages (package names for your handler classes)


    java -cp ${CLASSPATH} org.chorusbdd.chorus.Chorus -featurePaths ./features -handlerPackages com.mycompany
    or
    java -cp ${CLASSPATH} org.chorusbdd.chorus.Chorus -f ./features -h com.mycompany

Or to use System Properties:

    java -cp ${CLASSPATH} -DchorusFeaturePaths="./features" -DchorusHandlerPackages="com.mycompany" org.chorusbdd.chorus.Chorus

## Table of Chorus Interpreter Parameters ##
<br/>

<table width="650px">
<thead>
<tr><th>Switch</th><th>Short Form</th><th>System Property</th><th>Is Mandatory</th><th>Default</th><th>Example</th><th>Description</th>
</tr>
</thead>
<tbody>
<tr>
  <td>featurePaths</td>
  <td>-f</td>
  <td>chorusFeaturePaths</td>
  <td>true</td>
  <td></td>
  <td>-f c:mypath ..mypath ..mypathmyfeature.feature</td>
  <td>Relative or absolute paths to the directories containing your feature files or paths to specific feature files. Directories will be searched recursively</td>
</tr>
<tr>
  <td>handlerPackages</td>
  <td>-h</td>
  <td>chorusHandlerPackages</td>
  <td>true</td>
  <td></td>
  <td>-h com.mycompany.mycomponent</td>
  <td>Handler package names to restrict the search for handler classes. Any packages which are subpackages/descendants of the package names specified are also included</td>
</tr>
<tr>
  <td>stepMacroPaths</td>
  <td>-m</td>
  <td>chorusStepMacroPaths</td>
  <td>false</td>
  <td>Defaults to equal featurePaths</td>
  <td>-m c:\mystepmacros<br />chorus.util.logging.<br />StandardOutLogProvider</td>
  <td>Optionally allows your .stepmacro to be located in separate directory paths from you feature files. If not specified featurePaths will be used</td>
</tr>
<tr>
  <td>dryrun</td>
  <td>-d</td>
  <td>chorusDryRun</td>
  <td>false</td>
  <td>false</td>
  <td>-d (false|true)</td>
  <td>Whether to actually execute steps or just detect and log the discovery of handlers and step definitions</td>
</tr>
<tr>
  <td>showsummary</td>
  <td>-s</td>
  <td>chorusShowSummary</td>
  <td>false</td>
  <td>true</td>
  <td>-s (false|true)</td>
  <td>Whether to show the closing summary of pass/fail information</td>
</tr>
<tr>
  <td>tagExpression</td>
  <td>-t</td>
  <td>chorusTagExpression</td>
  <td>false</td>
  <td></td>
  <td>-t MyTagName</td>
  <td>One or more tags which can be used to restrict features which are executed</td>
</tr>
<tr>
  <td>jmxListener</td>
  <td>-j</td>
  <td>chorusJmxListener</td>
  <td>false</td>
  <td></td>
  <td>-j myhost.mydomain:1001</td>
  <td>Network address of an agent which will receive execution events as the interpreter runs</td>
</tr>
<tr>
  <td>suiteName</td>
  <td>-n</td>
  <td>chorusSuiteName</td>
  <td>false</td>
  <td>Test Suite</td>
  <td>-n My Suite Name</td>
  <td>Name for the test suite to be run</td>
</tr>
<tr>
  <td>showErrors</td>
  <td>-e</td>
  <td>chorusShowErrors</td>
  <td>false</td>
  <td>false</td>
  <td>-e (false|true)</td>
  <td>Whether stack traces should be shown in the interpreter output (rather than just a message) when step implementations throws exceptions</td>
</tr>
<tr>
  <td>logLevel</td>
  <td>-l</td>
  <td>chorusLogLevel</td>
  <td>false</td>
  <td>warn</td>
  <td>-l (trace|debug|info|warn|error|fatal)</td>
  <td>The log level to be used by Chorus' built in log provider</td>
</tr>
<tr>
  <td>logProvider</td>
  <td>-p</td>
  <td>chorusLogProvider</td>
  <td>false</td>
  <td></td>
  <td>-p org.chorusbdd.<br />chorus.util.logging.<br />StandardOutLogProvider</td>
  <td>The log provider which chorus uses for its log output and errors (n.b. the interpreter output is written to the interpreter process Standard out)</td>
</tr>
</tbody>
</table>
