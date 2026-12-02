package day2.part1;

public class Robot {

    private int counter = 0;
    private int currentPosition = 1;
    private static final int TOTAL_WAYPOINTS = 6;

    public void translateAndSum(Character next) {
        int nextPosition = 0;
        if (next.equals('r')) {
            nextPosition = 1;
        }
        else if (next.equals('o')) {
            nextPosition = 2;
        }
        else if (next.equals('y')) {
            nextPosition = 3;
        }
        else if (next.equals('g')) {
            nextPosition = 4;
        }
        else if (next.equals('b')) {
            nextPosition = 5;
        }
        else if (next.equals('v')) {
            nextPosition = 6;
        }

        if (currentPosition < nextPosition) {
            counter += (nextPosition - currentPosition);
        } else if (currentPosition > nextPosition) {
            counter += (TOTAL_WAYPOINTS - currentPosition + nextPosition);
        } else {
            counter += TOTAL_WAYPOINTS;
        }
        currentPosition = nextPosition;
    }

    public void insertStringAndCalculate(String s) {
        for (int i = 0; i < s.length(); i++) {
            translateAndSum(s.charAt(i));
        }
    }

    public int getCounter() {
        return counter;
    }
}
