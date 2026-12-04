class Solution {
    public boolean isPowerOfFour(int n) {
        if (n <= 0) {
            return false;
        }

        while (n % 4 == 0) {
            n = n / 4;
        }

        return n == 1;
    }
}


/*
First, check whether the number is less than or equal to zero. If yes, return false.

Use a while loop to check whether the number is divisible by 4.

If divisible, divide the number by 4.

Repeat until it is no longer divisible by 4.

Finally, check whether the remaining number is equal to 1.

If it is 1, return true; otherwise, return false
*/
