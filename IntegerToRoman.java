// problem: https://leetcode.com/problems/integer-to-roman/
public class IntegerToRoman {
    public String intToRoman(int num) {
        int[] values = {
                1000, 900, 500, 400,
                100,  90,  50,  40,
                10,   9,   5,   4,
                1
        };
        String[] symbols = {
                "M",  "CM", "D",  "CD",
                "C",  "XC", "L",  "XL",
                "X",  "IX", "V",  "IV",
                "I"
        };
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < values.length && num > 0 ; i++) {
            int count = num / values[i];
            if (count > 0) {
                result.repeat(symbols[i], count);
                num = num % values[i];
            }
        }
        return result.toString();
    }
}
