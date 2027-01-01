# A collection of Executable specifications

How do you know that a specification is true? You execute it. These are small examples of specifications written in
Markdown and executed with [Varar](https://varar.dev).

This is the code for a series of blog posts I'm writing about Varar. Don't expect realistic applications. I keep each
example small and add one new thing at a time, so you can see how the parts are connected.

## Run an example

You need Java 25. Each example is its own Maven project, and the Maven wrapper is included:

```shell
cd word-count
./mvnw test
```

The build should pass. Change a number in [the specification](./word-count/varar/word-count.md) and run it again. Now it
should fail.

## Examples

| # | Example                    | Concept                              | Blog post                                                     |
|---|----------------------------|--------------------------------------|---------------------------------------------------------------|
| 1 | [Word count](./word-count) | Stimulus, sensor and inline values   | [Executable specifications, the simplest possible example][1] |
| 2 | [Leap year](./leap-year)   | A table where each row is an example | Planned                                                       |

## Planned

These are the examples I plan to write next, in this order:

| # | Example                      | Concept                                                     |
|---|------------------------------|-------------------------------------------------------------|
| 3 | Shopping cart                | Several stimuli that build up state                         |
| 4 | Shopping cart with prices    | A custom parameter, `{money}`                               |
| 5 | Cash machine                 | An expected failure, an amount the machine can't pay out    |
| 6 | Cash machine with a database | The same specification, in process and out of process       |
| 7 | Paying for the shopping cart | A handrolled stub that replaces an external payment service |
| 8 | Shopping cart over HTTP      | A Javalin backend with a database, at its own level         |
| 9 | Shopping cart in the browser | A React front end, verified with Playwright                 |

I have more ideas than plans. The rest are in [IDEAS.md](./IDEAS.md).

[1]: https://www.thinkcode.se/blog/2027/01/04/executable-specifications-the-simplest-possible-example
