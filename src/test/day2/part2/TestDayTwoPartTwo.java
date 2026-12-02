package test.day2.part2;

import day2.part1.Robot;
import helper.InputFileReaderHelper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestDayTwoPartTwo {

    private Robot robot;

    @BeforeEach
    void setup(){
        this.robot = new Robot();
    }

    @Test
    void testMaximumDistanceExample1(){
        robot.maximiseDistance("rybryb");
        assertEquals(32,robot.getCounter());
    }

    @Test
    void testMaximumDistanceExample2(){
        robot.maximiseDistance("vrvbvg");
        assertEquals(33,robot.getCounter());
    }

    @Test
    void testMaximumDistanceExample3(){
        robot.maximiseDistance("groovyyoyo");
        assertEquals(55,robot.getCounter());
    }

    @Test
    void testMaximumDistanceExample4(){
        robot.maximiseDistance("roygbvroygbvroygbv");
        assertEquals(103,robot.getCounter());
    }

    @Test
    void testMaximumCalculation(){
        robot.maximiseDistance(InputFileReaderHelper.readStringFromFile("src/test/day2/input.txt"));
        assertEquals(5845,robot.getCounter());
    }
}
