class Solution {
    public boolean canWinNim(int n) {
        return n % 4 != 0;
    }
}


/* There are n stones on a table. Two players take turns removing 1, 2, or 3 stones. You always play first, and the player who removes the last stone wins.

Return true if you can win the game, assuming both players play optimally.

Approach

Check whether the number of stones is divisible by 4.

If n % 4 == 0, return false.

Otherwise, return true.*/
