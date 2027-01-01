# Leap year

How many days are there in a year? It's 365, except when it's 366. The rules are short, but easy to get wrong:

- A year divisible by 4 is a leap year.
- A year divisible by 100 is not, even though it's divisible by 4.
- A year divisible by 400 is a leap year after all.

The specification is a table in a Markdown file, and [Varar](https://varar.dev) executes it. If you haven't used Varar
before, start with [Word count](../word-count).

## The specification

This is the table in [varar/leap-year.md](./varar/leap-year.md):

```markdown
Each year has a number of days:

| year | days |
|------|------|
| 2023 | 365  |
| 2024 | 366  |
| 1900 | 365  |
| 2000 | 366  |
```

Each row is an example of its own. That works because the sentence above the table mentions both column names, `year` and
`days`. The step gets one row at a time and returns the number of days, and Varar compares it with the number in the
table.

## Run it

You need Java 25. The Maven wrapper downloads Maven for you.

```shell
./mvnw test
```

## See it fail

What happens if we forget the last rule? Remove the check for `year % 400` in
[LeapYear.java](./src/main/java/se/thinkcode/LeapYear.java) and run it again. Three rows still pass, but not the year
2000:

```text
line 10: expected "366", got "365"
```

Line 10 is a line in the specification, not in the Java code.

## The parts

| File                                                           | Purpose                                                        |
|----------------------------------------------------------------|----------------------------------------------------------------|
| [varar/leap-year.md](./varar/leap-year.md)                     | The specification                                              |
| [LeapYearSteps.java](./src/test/java/varar/LeapYearSteps.java) | Connects the table in the specification to the production code |
| [LeapYear.java](./src/main/java/se/thinkcode/LeapYear.java)    | The production code                                            |
| [RunVararTest.java](./src/test/java/varar/RunVararTest.java)   | Runs the specification with JUnit                              |
| [varar.config.json](./varar.config.json)                       | Tells Varar where the specifications and the steps are         |
| [varar.lock](./varar.lock)                                     | The sentence above the table. It doesn't notice a removed row  |
