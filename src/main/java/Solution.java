public class Solution {
    /**
     * DO NOT MODIFY THE METHOD NAME OR THE PARAMETERS
     * PLEASE REFER TO THE PROBLEMS.MD FILE FOR QUESTION DETAILS
     **/

    public Solution() {}

    public String everyOtherChar(String str) {
        String newstr = "";
        for (int i=0; i<str.length(); i+=2) {
            if (!str.substring(i, i+1).equals(" ")) {
                newstr += str.substring(i, i+1);
            }
        }
        return newstr;
    }

    public int halvingSteps(int num) {
        int count=0;
        while (num>1) {
            num /= 2;
            count++;
        }
        return count;
    }

    public double factorial(int num) {
        double res = 1;
        while (num>0) {
            res *= num;
            num--;
        }
        return res;
    }

    public String rightTriangle(int rows, String symbol) {
        String tri = "";
        for (int i=1; i<=rows; i++) {
            for (int j=0; j<i; j++) {
                tri += symbol;
            }
            tri += "\n";
        }
        return tri;
    }

    public static void main(String[] args) {
    Solution s = new Solution();
    System.out.println(s.everyOtherChar("d f c l m n b b c o m p u t e r "));   // should print Cmue
    System.out.println(s.factorial(170));             // should print 4
    System.out.print(s.rightTriangle(3, "der"));          // should print a triangle
}
}
