import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

// Visible tests for the U2C1 Programming Challenge.
// Grading runs these tests plus additional hidden tests, so passing every
// test here does not guarantee a full score. Editing this file has no effect
// on your grade.
public class SolutionTest {

    // everyOtherChar

    @Test
    public void testEveryOtherChar() {
        Solution s = new Solution();
        assertEquals("Cmue", s.everyOtherChar("Computer"));
    }

    @Test
    public void testEveryOtherCharSkipsSpaces() {
        // Indexes 0, 2, 4 are a, " ", d - the space at index 2 is skipped.
        Solution s = new Solution();
        assertEquals("ad", s.everyOtherChar("ab cd"));
    }

    @Test
    public void testEveryOtherCharno() {
        // space space space sahur
        Solution s = new Solution();
        assertEquals("", s.everyOtherChar("      "));
    }

    @Test
    public void testEveryOtherCharone() {
        // space space space sahur
        Solution s = new Solution();
        assertEquals("m", s.everyOtherChar("m"));
    }

    @Test
    public void testEveryOtherChartwo() {
        // space space space sahur
        Solution s = new Solution();
        assertEquals("m", s.everyOtherChar("mn"));
    }

    @Test
    public void testEveryOtherCharrealno() {
        // test if it handles empty
        Solution s = new Solution();
        assertEquals("", s.everyOtherChar(""));
    }

    // halvingSteps

    @Test
    public void testHalvingStepsEven() {
        Solution s = new Solution();
        assertEquals(4, s.halvingSteps(30));
    }

    @Test
    public void testHalvingStepsOdd() {
        Solution s = new Solution();
        assertEquals(5, s.halvingSteps(45));
    }

    @Test
    public void testHalvingSteps0() {
        Solution s = new Solution();
        assertEquals(0, s.halvingSteps(0));
    }

    @Test
    public void testHalvingSteps1() {
        Solution s = new Solution();
        assertEquals(0, s.halvingSteps(1));
    }

    // factorial

    @Test
    public void testFactorialFive() {
        Solution s = new Solution();
        assertEquals(120.0, s.factorial(5), 1e-9);
    }

    @Test
    public void testFactorialZero() {
        // 0! is 1, not 0.
        Solution s = new Solution();
        assertEquals(1.0, s.factorial(0), 1e-9);
    }

        @Test
    public void testFactorial1() {
        Solution s = new Solution();
        assertEquals(1, s.factorial(1), 1e-9);
    }

    // rightTriangle

    @Test
    public void testRightTriangleThreeRows() {
        Solution s = new Solution();
        assertEquals("*\n**\n***\n", s.rightTriangle(3, "*"));
    }

    @Test
    public void testRightTriangleOneRow() {
        Solution s = new Solution();
        assertEquals("*\n", s.rightTriangle(1, "*"));
    }

    @Test
    public void testRightTriangleZeroRow() {
        Solution s = new Solution();
        assertEquals("", s.rightTriangle(0, "*"));
    }
}
