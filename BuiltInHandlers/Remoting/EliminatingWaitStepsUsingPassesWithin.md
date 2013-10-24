
One problem which occurs when testing components in a distributed architecture which send messages amongst themselves is 
that it is frequently necessary to wait for a message to be received and processed in one or or more components before 
a tested condition will pass. 

This is especially the case where the messaging in use is of the asynchronous publish subscribe variety
rather than a synchronous remote procedure call.

Have you seen features which look like this?

    Given I set the price to 999 in myPricer
    And I wait 1 second
    Then the price is 999 in traderUI

Here the latency in the price change message between the myPricer and the traderUI components has forced us to add a sleep between
the two steps. Of course we'd hope the latency would be a lot less than 1 second. However, to avoid spurious failures during
our test suite we are always forced to use for an upper bound wait period.
                           
The effect of this is

- the tests take longer to run (probably a lot longer)
- the tests are less easy to read and understand

###PassesWithin###

Chorus provides a solution to this in the form of the `@PassesWithin` annotation

This can be added to any step method implementation. Then, when the Chorus interpreter executes the step, it will poll the step method repeatedly 
for a predetermined length of time waiting for it to pass.

The step is considered to pass when it does not throw an AssertionError or other Throwable

This is how it looks:

    @Step("the price is [\d\.]+")
    @PassesWithin( length=1, timeUnit=TimeUnit.SECONDS)
    public void checkPrice(double price) {
        double currentPrice = getPrice();
        ChorusAssert.assertEquals(price, currentPrice);
    }

The above step would be polled repeatedly for one second. It will fail initially (the assertion error will be suppressed) but at some point within
the one second period it should pass and the scenario will continue. This is much more efficient, both in speed of execution and clarity, than adding 
a sleep step to the feature.

###Modes###


