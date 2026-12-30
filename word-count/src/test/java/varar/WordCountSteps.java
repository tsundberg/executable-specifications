package varar;

import dev.varar.State;
import dev.varar.StepDefinitions;
import dev.varar.Steps;
import se.thinkcode.WordCount;

public final class WordCountSteps implements StepDefinitions<WordCountSteps.Context> {
    public record Context(String sentence) implements State {
    }

    @Override
    public void register(Steps<Context> steps) {
        steps.state(() -> new Context(""));

        steps.stimulus("The sentence {string}", (Context context, String sentence) -> {
                    return new Context(sentence);
                }
        );

        steps.sensor("has {int} word(s)", (Context context, Integer expected) -> {
                    String sentence = context.sentence();
                    WordCount wordCount = new WordCount();

                    return wordCount.countWords(sentence);
                }
        );
    }
}


