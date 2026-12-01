package day1.part1;

import java.util.HashMap;
import java.util.Map;

public class Shed {
    private HashMap<Integer, Integer> contraptions;

    public HashMap<Integer, Integer> getContraptions() {
        return contraptions;
    }

    public void setContraptions(HashMap<Integer, Integer> contraptions) {
        this.contraptions = contraptions;
    }

    public int findMaximumKey(){
        return getContraptions().entrySet().stream().max(Map.Entry.comparingByValue()).map(Map.Entry::getKey).orElseThrow();
    }

    public int calculateMaxesFromEntries(int n) {
        var max = 1;
        for(int i = 0; i <n ;i++){
            var maxKey = findMaximumKey();
            max = max * maxKey;
            getContraptions().remove(maxKey);
        }

        return max;
    }
}
