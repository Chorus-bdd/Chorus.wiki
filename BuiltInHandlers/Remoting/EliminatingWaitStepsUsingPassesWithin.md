
One problem which occurs when testing components in a distributed architecture is due to messaging latency.
Since the tests often involve components sending messages to each other, it is frequently necessary to wait for a message to be received and processed in one or or more components before a step will pass. 

This is especially an issue where the messaging in use involves asynchronous message queue or publish subscribe middleware, rather than a synchronous RPC (remote procedure call) architecture.

Have you seen features which look like this?

    Given I set the price to 999 in myPricer
    And I wait 1 second
    Then the price is 999 in traderUI

Here the latency in the price change message between the myPricer and the traderUI components has forced us to add a sleep between
the two steps. Of course we hope the latency will be a lot less than 1 second, however, to avoid occasional failures during
our test suites we are always forced to use an upper bound as the wait period.
                           
The effect of this is

- the tests take longer to run (probably a lot longer)
- the tests are less easy to read and understand since there are so many wait steps

###PassesWithin###

Chorus provides a solution to this conundrum in the form of the `@PassesWithin` annotation

This can be added to any step implementation. When the Chorus interpreter executes the step, it will poll the step method repeatedly 
for a length of time waiting for it to pass.

The step is considered to pass when it does not throw an AssertionError or other Throwable (which will be the outcome if you use either JUnit or ChrousAssert assertions and these fail)

This is how it looks:

    @Step("the price is [\d\.]+")
    @PassesWithin( length=1, timeUnit=TimeUnit.SECONDS)
    public void checkPrice(double price) {
        double currentPrice = getPrice();
        ChorusAssert.assertEquals(price, currentPrice);
    }

The above step would be polled repeatedly for one second. It will fail initially (and at this point the assertion error will be suppressed) but at some point later within the one second period it should pass, so the step will be passed and the scenario will continue. 

If the step method is still failing with an error after one second has elapsed, then the error will be propagated, and the step will fail

This is much more efficient, both in speed of execution and in clarity, than adding a sleep step to the scenario.

###Poll Mode###

There are two modes under which `@PassesWithin` can operate, UNTIL_FIRST_PASS and PASS_THROUGHOUT_PERIOD

The first of these UNTIL_FIRST_PASS operates as described above, and this is by far the most common case.

The second, PASS_THROUGHOUT_PERIOD is used to check that the step passes at the outset, and continues to pass throughout the entirety of the period.
This can be useful to check for example that a condition does not change following an action taking place.

You can select the Poll Mode in the annotation. By default this is UNTIL_FIRST_PASS

    `@PassesWithin( length=1, timeUnit=TimeUnit.SECONDS pollMode = PollMode.PASS_THROUGHOUT_PERIOD)`
    
###Polling Frequency###

You can control the frequency at which the step method is polled during the period. 
To do this set the pollFrequencyInMilliseconds parameter:

`@PassesWithin( length=1, timeUnit=TimeUnit.SECONDS, pollFrequencyInMilliseconds = 50 )`

###Default Parameter Values###

You don't even need to set the length of the poll period. The default is 10 seconds.
`@PassesWithin`
So the above annotation with no parameters implies waiting for up to ten seconds for a condition to pass, polling every 200ms




