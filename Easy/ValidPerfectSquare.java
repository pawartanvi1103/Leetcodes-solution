class Solution {
    public boolean isPerfectSquare(int num) {
        if (num < 1) {
            return false;
        }

        int i = 1;

        while (i <= num / i) {
            if (i * i == num) {
                return true;
            }
            i++;
        }

        return false;
    }
}

/*
First, check whether the number is less than 1. If yes, return false.

Initialize a variable i = 1.

Use a while loop to check numbers starting from 1.

Check whether i * i is equal to num.

If both are equal, return true.

Otherwise, increment i and continue.

If no perfect square is found, return false.

*/
