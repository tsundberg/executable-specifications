# Word count

How many words are there in a sentence? This example counts them. The specification is a Markdown file, and
[Varar](https://varar.dev) executes it.

It's a small and rather uninteresting problem. That makes it easier to see how the parts are connected. I explain them in
the blog post [Executable specifications, the simplest possible example][1].

## The specification

These are the examples in [varar/word-count.md](./varar/word-count.md):

```markdown
The sentence "hello brave world" has 3 words.

The sentence "one" has 1 word.
```

Each paragraph is an example. Varar runs the Java code with the sentence and compares the answer with the number in the
text.

## Run it

You need Java 25. The Maven wrapper downloads Maven for you.

```shell
./mvnw test
```

## See it fail

The build passes. That doesn't tell you much until you have seen it fail, so let's cheat. Replace the last line of
`countWords` in
[WordCount.java](./src/main/java/se/thinkcode/WordCount.java) with

```java
return 3;
```

and run it again. The first example still passes, but the second one reveals the cheating:

```text
line 5: expected "1", got "3"
```

Line 5 is a line in the specification, not in the Java code.

## The parts

| File                                                                | Purpose                                                       |
|---------------------------------------------------------------------|---------------------------------------------------------------|
| [varar/word-count.md](./varar/word-count.md)                        | The specification                                             |
| [WordCountSteps.java](./src/test/java/varar/WordCountSteps.java)    | Connects the text in the specification to the production code |
| [WordCount.java](./src/main/java/se/thinkcode/WordCount.java)       | The production code                                           |
| [RunVararTest.java](./src/test/java/varar/RunVararTest.java)        | Runs the specification with JUnit                             |
| [varar.config.json](./varar.config.json)                            | Tells Varar where the specifications and the steps are        |
| [varar.lock](./varar.lock)                                          | The known examples, so the build fails if one stops running |

[1]: https://www.thinkcode.se/blog/2027/01/04/executable-specifications-the-simplest-possible-example
