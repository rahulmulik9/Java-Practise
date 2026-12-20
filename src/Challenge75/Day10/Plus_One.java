package Challenge75.Day10;

//today id dec 20 ,2026
//you havent started the study yet
//What you gonna do
//you have to study to switch
//other wise there is no way to get the iphone
//please study  at least small day
import java.util.Arrays;

/*
You are given a large integer represented as an integer array digits, where each digits[i] is the ith digit of the integer.
The digits are ordered from most significant to least significant in left-to-right order. The large integer does not contain any leading 0's.
Increment the large integer by one and return the resulting array of digits.*/
public class Plus_One {
    public static void main(String[] args) {
        int[] nums={1,2,3};
        Arrays.stream(new SolutionPlusOne().plusOne(nums)).forEach(System.out::print);
    }
}

class SolutionPlusOne {
    public int[] plusOne(int[] digits) {
        int n = digits.length;

        for (int i = n - 1; i >= 0; i--) {
            if (digits[i] < 9) {
                digits[i]++;
                return digits;
            }
            digits[i] = 0;
        }

        // All digits were 9, create a new array
        int[] result = new int[n + 1];
        result[0] = 1; // rest are already 0
        return result;
    }
}

