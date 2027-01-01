package varar;

import dev.varar.State;
import dev.varar.StepDefinitions;
import dev.varar.Steps;
import se.thinkcode.LeapYear;

import java.util.Map;

public final class LeapYearSteps implements StepDefinitions<LeapYearSteps.Context> {
    public record Context() implements State {
    }

    @Override
    public void register(Steps<Context> steps) {
        steps.state(() -> new Context());

        steps.sensor("Each year has a number of days", (Context context, Map<String, String> row) -> {
                    int year = Integer.parseInt(row.get("year"));
                    LeapYear leapYear = new LeapYear();
                    int days = leapYear.daysIn(year);

                    return Map.of("days", String.valueOf(days));
                }
        );
    }
}
