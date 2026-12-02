package day2.part1;

import java.util.HashMap;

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

    public void maximiseDistance(String input) {
        var buckets = new HashMap<Character, Integer>();
        //count of each character
        for(int i = 0; i < input.length(); i++){
            buckets.put(input.charAt(i), buckets.getOrDefault(input.charAt(i), 0) +1);
        }
        //sort
        var stringBuilder = new StringBuilder();
        //start with r
        appendCharToBuilder(buckets, stringBuilder, 'r');
        //and then the rest in reverse
        appendCharToBuilder(buckets, stringBuilder, 'v');
        appendCharToBuilder(buckets, stringBuilder, 'b');
        appendCharToBuilder(buckets, stringBuilder, 'g');
        appendCharToBuilder(buckets, stringBuilder, 'y');
        appendCharToBuilder(buckets, stringBuilder, 'o');

        insertStringAndCalculate(stringBuilder.toString());
    }

    private static void appendCharToBuilder(HashMap<Character, Integer> buckets, StringBuilder stringBuilder, Character key) {
        var value = buckets.get(key);
        if(value != null){
            stringBuilder.repeat(key, Math.max(0, buckets.get(key)));
        }
    }
}
