package test.day1.part1;

import day1.part1.Shed;
import helper.InputFileReaderHelper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class TestDayOne {
    private Shed shed;

    @BeforeEach
    void setup(){
        this.shed = new Shed();
        this.shed.setContraptions(new HashMap<>());
    }

    @Test
    void createShed(){
        assertNotNull(shed);
    }

    @Test
    void createContraptionsAndInjectIntoShed(){
        assertNotNull(shed.getContraptions());
    }

    @Test
    void findMaximumKeyOfShed(){
        shed.getContraptions().put(0,2);
        shed.getContraptions().put(1,2);
        shed.getContraptions().put(2,2);
        shed.getContraptions().put(3,0);
        shed.getContraptions().put(4,0);

        assertEquals(0,shed.findMaximumKey());
    }

    @Test
    void calculateIdOfNMaxes(){
        shed.getContraptions().put(1,2);
        shed.getContraptions().put(2,2);
        shed.getContraptions().put(3,2);
        shed.getContraptions().put(4,0);
        shed.getContraptions().put(5,0);

        assertEquals(6, shed.calculateMaxesFromEntries(3));
    }

    @Test
    void calculateIdsBasedOnInput(){
        var input = InputFileReaderHelper.readIntegersFromFile("src/test/day1/part1/input.txt");
        input.forEach(entry -> shed.getContraptions().put(entry, shed.getContraptions().getOrDefault(entry,0)+1));

        assertEquals(289762200, shed.calculateMaxesFromEntries(3));
    }

}
