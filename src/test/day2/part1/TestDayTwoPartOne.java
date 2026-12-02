package test.day2.part1;

import day2.part1.Robot;
import helper.InputFileReaderHelper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TestDayTwoPartOne {

    private Robot robot;

    @BeforeEach
    void setup() {
        this.robot = new Robot();
    }

    @Test
    void testExampleWaypoint0() {
        robot.insertStringAndCalculate("obbvb");
        assertEquals(16, robot.getCounter());
    }

    @Test
    void testExampleWaypoint1() {
        robot.insertStringAndCalculate("roygbv");
        assertEquals(11, robot.getCounter());
    }

    @Test
    void testExampleWaypoint2() {
        robot.insertStringAndCalculate("vbgyor");
        assertEquals(30, robot.getCounter());
    }

    @Test
    void testExampleWaypoint3() {
        robot.insertStringAndCalculate("vvvvvv");
        assertEquals(35, robot.getCounter());
    }

    @Test
    void readInputAndScatterToBuckets() {
        var program = InputFileReaderHelper.readStringFromFile("src/test/day2/input.txt");
        robot.insertStringAndCalculate(program);
        assertNotEquals(0, robot.getCounter());
    }

    @Test
    void testFurthersWaypointCalculation() {
        readInputAndScatterToBuckets();
        assertEquals(3568,robot.getCounter());
    }
}
