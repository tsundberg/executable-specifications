# Leap year

How many days are there in a year? It's 365, except when it's 366. The rules are short, but easy to get wrong:

- A year divisible by 4 is a leap year.
- A year divisible by 100 is not, even though it's divisible by 4.
- A year divisible by 400 is a leap year after all.

The specification is going to be a table in a Markdown file, where each row is an example.
[Varar](https://varar.dev) executes it.

## Run it

You need Java 25. The Maven wrapper downloads Maven for you.

```shell
./mvnw test
```
