    package se.thinkcode;

public class LeapYear {
    public int daysIn(int year) {
        if (isLeapYear(year)) {
            return 366;
        }

        return 365;
    }

    private boolean isLeapYear(int year) {
        if (year % 400 == 0) {
            return true;
        }

        if (year % 100 == 0) {
            return false;
        }

        return year % 4 == 0;
    }
}
