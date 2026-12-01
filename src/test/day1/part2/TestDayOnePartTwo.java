package test.day1.part2;

import day1.Shed;
import helper.InputFileReaderHelper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestDayOnePartTwo {
    private Shed shed;

    private int getMinKey() {
        return shed.findKey(a -> a.min(Map.Entry.comparingByValue()));
    }

    @BeforeEach
    void setup(){
        this.shed = new Shed();
        this.shed.setContraptions(new HashMap<>());
    }

    @Test
    void findMinimumKeyOfShed(){
        shed.getContraptions().put(1,2);
        shed.getContraptions().put(2,2);
        shed.getContraptions().put(3,2);
        shed.getContraptions().put(4,0);
        shed.getContraptions().put(5,0);

        assertEquals(4, getMinKey());
    }

    @Test
    void calculateIdOfNMinimums(){
        shed.getContraptions().put(6,1);
        shed.getContraptions().put(2,2);
        shed.getContraptions().put(3,2);
        shed.getContraptions().put(4,0);
        shed.getContraptions().put(5,0);

        assertEquals(120, shed.calculateProductFromEntries(_ -> getMinKey()));
    }

    @Test
    void calculateIdsBasedOnInput(){
        var input = InputFileReaderHelper.readIntegersFromFile("src/test/day1/input.txt");
        input.forEach(entry -> shed.getContraptions().put(entry, shed.getContraptions().getOrDefault(entry,0)+1));

        assertEquals(67156852, shed.calculateProductFromEntries(_ -> getMinKey()));
    }

}
