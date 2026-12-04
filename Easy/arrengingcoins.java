class Solution {
    public int arrangeCoins(int n) {
        int row = 1;

        while (n >= row) {
            n = n - row;
            row++;
        }

        return row - 1;
    }
}

/*
Initialize row = 1.

Use a while loop to check whether the available coins are enough to complete the current row.

Subtract the coins used in the current row from n.

Increment the row number.

Repeat until there are not enough coins to complete the next row.

Return row - 1 because the last row could not be completed.

*/
