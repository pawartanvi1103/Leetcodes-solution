class Solution {
    public boolean isUgly(int n) {
        if(n <= 0){
            return false;
        }
        while(n % 2 == 0){
            n = n / 2;
        }
        while(n % 3 == 0){
            n = n / 3;
        }
        while(n % 5 == 0){
            n = n / 5;
        }
        return n == 1;
    }
}


/* Given an integer n, determine whether it is an Ugly Number.

An Ugly Number is a positive number whose prime factors contain only 2, 3, and 5.

Return true if the number is an Ugly Number; otherwise, return false.

Approach

First, check whether the number is positive. If n <= 0, return false.

Divide the number by 2 repeatedly as long as it is divisible by 2.

Divide the remaining number by 3 repeatedly.

Divide the remaining number by 5 repeatedly.

Finally, check whether the remaining number is equal to 1.

If it is 1, return true; otherwise, return false */
