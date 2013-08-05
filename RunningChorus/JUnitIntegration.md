# JUnit Integration #


Chorus’ JUnit integration enables you to run your Chorus features as a suite of JUnit tests. This means they can be executed by tools (such as IDE) which provide JUnit support.

To create a JUnit test suite from your Chorus features, define a class with a static method `suite()`, as demonstrated below. JUnit tools should be able to recognize this class as a source for JUnit test cases.

	import junit.framework.TestSuite;
	import org.chorusbdd.chorus.ChorusJUnitRunner;
	import org.junit.runner.RunWith;
    import org.junit.runners.AllTests;

    @RunWith(AllTests.class)
	public class TestChorusTests {
	
	    public static TestSuite suite() {
	
	       return ChorusJUnitRunner.suite("-f ./features -h com.mycompany.myapp")
	    }
	}


The above example will find any .feature files in the directory ‘./features’ and its subdirectories, and run each feature as a separate JUnit test.

You can pass to the suite() method any parameters you would be able to pass to Chorus on the command line.

Adding a JUnit test suite for your Chorus features is also the easiest way to make your test run as part of an Ant or or Maven build.





