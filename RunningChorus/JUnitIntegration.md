# JUnit Integration #

Many IDE and build or continuous integration tools have good support for JUnit, which often includes reporting on test results. This makes JUnit integration an important feature of Chorus. 

Chorus’ JUnit integration enables you to expose your Chorus features as a suite of JUnit tests. This means they can be executed by tools which provide such JUnit integration.

Adding a JUnit test suite for your Chorus features is also the easiest way to make your test run as part of an Ant or or Maven build.

To create a JUnit test suite from your Chorus features, define a class with a static method `suite()`, as demonstrated below. JUnit tools should be able to discover the suite method, and call it to generate the suite of JUnit tests.

The `ChorusJUnitRunner` class can be passed all the usual Chorus parameters, and can create a suite for you:

	import junit.framework.TestSuite;
	import org.chorusbdd.chorus.ChorusJUnitRunner;

	public class TestChorusTests {
	
	    public static TestSuite suite() {
	
	       return ChorusJUnitRunner.suite("-f ./features -h com.mycompany.myapp")
	    }
	}


The above example will find any .feature files in the directory ‘./features’ and its subdirectories, and run each feature as a separate JUnit test.

Of course, if you specify a single feature file with the -f switch (e.g. `-f ./myPath/myFeature.feature`) then JUnit will run just a single feature.




