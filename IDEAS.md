# Ideas

Things I might write about. I don't promise anything. When I decide to do one of them, I move it to the plan in the
[README](./README.md).

## Examples

| Example                       | What it shows                                                |
|-------------------------------|--------------------------------------------------------------|
| The last kettle               | Two people want the same thing, and only one can have it     |
| Shuffle a deck of cards       | Randomness, when the answer is different every time          |
| Anna can't see Bo's orders    | Something that must not happen                               |
| A price label                 | A result you look at, compared as an image                   |
| Return a kettle               | Controlling time in a decision: a receipt, and within a year |
| Gilded Rose                   | Adding a specification to existing code                      |
| A bad specification, improved | Rewriting steps about buttons and fields in domain language  |
| Word count in two languages   | The same specification for two implementations               |
| Receipt                       | Comparing multi-line output with a code block                |
| From Cucumber to Varar        | Moving a small feature file to Varar                         |
| Order confirmation by email   | Checking something that happens later, without `sleep`       |
| Swedish cash rounding         | 10.49 kr costs 10 kr in cash, but 10.49 kr by card           |
| The oath of Vár               | Two people swear an oath and one of them breaks it           |
| A lift with opinions          | Who gets picked up first when three people press the button  |

## Blog posts without code

- **Where do the examples come from?** Use Example Mapping on free shipping. Orders of €50.00 or more ship for free. What
  happens if a discount takes the price below €50.00? Somebody has to ask that question, preferably before we write any
  code. I wrote about Example Mapping in [Finding the unknown unknown][1] in 2017. This post should come before the
  shopping cart gets its more interesting rules.

## Notes for the ideas

- **The last kettle:** Anna and Bo both have it in their carts. Anna pays first. Bo is told that it's sold out, and he
  isn't charged. Does putting it in the cart reserve it? For how long? This specifies the rule. Two payments in the same
  millisecond need a test of their own.
- **Shuffle a deck of cards:** control the randomness when the rules depend on it. Say which cards are on top, and Anna
  wins with a king over a 7. Don't control it when the promise is always true: a shuffled deck has 52 different cards. A
  shuffle that does nothing keeps that promise too, so we also need two shuffled decks with different orders. Avoid a
  fixed seed, because nobody can tell if the expected order is right. Is the shuffle fair? That needs statistics and a
  test of its own.
- **A price label:** make it an SVG. Varar doesn't compare images, you write a comparator that does, and for an SVG it
  only has to compare text. The drawback is that two labels can look the same and still differ as text. Image comparison
  was new in Varar 0.11.0, so check if it has changed before writing this one. The guide is [Compare images][2].
- **Return a kettle:** is exactly one year later still within a year? What if Anna bought it on 29 February? The answer
  should say why she can't return it, "no receipt" or "too late".

## Notes for the planned examples

- **Leap year:** the code is done. Tell the story about 30 February in the post, not in the code. Sweden had one in 1712,
  so that year had 367 days. Mention that `varar.lock` doesn't notice if a row is removed from the table.
- **Cash machine:** the machine has one €50 note and three €20 notes, and Anna withdraws €60. If you start with the
  largest note, you can't pay the last €10. Three €20 notes work.
- **Cash machine with a database:** I want to use JDBI. I haven't decided on the database. Embedded H2 is easy to run,
  but it's still in process. PostgreSQL in Testcontainers is out of process, but then you need Docker. Use a Varar group
  to select the level, and let `./mvnw test` stay in process.
- **Paying for the shopping cart:** I don't want to pay €1 every time the tests run, so the build uses a stub. The
  payment provider's sandbox could be a second level. I can live with paying €1 in a manual check when we deploy.
- **Shopping cart in the browser:** keep the business rules in the Java code and verify them in process. React should only
  show what the backend returns. One or two examples in the browser are enough to know that the parts are connected.
  Build one executable jar with both React and Javalin in it, and let it read the port from `PORT`. I won't deploy it
  myself, but it should be easy to see how you could, on Scalingo for example. It uses the payment stub, never a real
  payment service.

[1]: https://www.thinkcode.se/blog/2017/12/20/finding-the-unknown-unknown
[2]: https://varar.dev/how-to/compare-images/
