# JUnit Integration #

JUnit integration is an important feature, because many IDE and build or continuous integration tools have good support for JUnit, which often includes reporting on test results. 

Chorus’ JUnit integration enables you to expose your Chorus features as a suite of JUnit tests – so that they can be executed by tools which provide such JUnit integration.

Adding a JUnit test suite for your Chorus features is the easiest way to make your test run as part of an ant or or maven build.

To do this, define a class with a static method `suite()`, as demonstrated below. The `ChorusJUnitRunner` class can be passed all the usual Chorus parameters, and can create a suite for you:

	import junit.framework.TestSuite;
	import org.chorusbdd.chorus.ChorusJUnitRunner;

	public class TestChorusTests {
	
	    public static TestSuite suite() {
	
	       return ChorusJUnitRunner.suite("-f ./features -h com.mycompany.myapp")
	    }
	}


The above example will find any .feature files in the directory ‘./features’ and its subdirectories, and run each feature as a separate JUnit test.

Of course, if you specify a single feature file with the -f switch (e.g. `-f ./myPath/myFeature.feature`) then JUnit will run just a single feature.




