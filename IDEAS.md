# Ideas

Things I might write about. I don't promise anything. When I decide to do one of them, I move it to the plan in the
[README](./README.md).

## Examples

| Example                       | What it shows                                               |
|-------------------------------|-------------------------------------------------------------|
| Free trial that expires       | Controlling time, so examples can say "Today is 1 March"    |
| Gilded Rose                   | Adding a specification to existing code                     |
| A bad specification, improved | Rewriting steps about buttons and fields in domain language |
| Word count in two languages   | The same specification for two implementations              |
| Receipt                       | Comparing multi-line output with a code block               |
| From Cucumber to Varar        | Moving a small feature file to Varar                        |
| Order confirmation by email   | Checking something that happens later, without `sleep`      |

## Blog posts without code

- **Where do the examples come from?** Use Example Mapping on free shipping. Orders of €50.00 or more ship for free. What
  happens if a discount takes the price below €50.00? Somebody has to ask that question, preferably before we write any
  code. I wrote about Example Mapping in [Finding the unknown unknown][1] in 2017. This post should come before the
  shopping cart gets its more interesting rules.

## Notes for the planned examples

- **Bank account with a database:** I want to use JDBI. I haven't decided on the database. Embedded H2 is easy to run,
  but it's still in process. PostgreSQL in Testcontainers is out of process, but then you need Docker. Use a Varar group
  to select the level, and let `./mvnw test` stay in process.
- **Paying for the shopping cart:** I don't want to pay €1 every time the tests run, so the build uses a stub. The
  payment provider's sandbox could be a second level. I can live with paying €1 in a manual check when we deploy.
- **Shopping cart in the browser:** keep the business rules in the Java code and verify them in process. React should only
  show what the backend returns. One or two examples in the browser are enough to know that the parts are connected.

[1]: https://www.thinkcode.se/blog/2017/12/20/finding-the-unknown-unknown
