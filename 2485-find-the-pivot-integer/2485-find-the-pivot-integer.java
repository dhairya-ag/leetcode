class Solution {
    public int pivotInteger(int n) {
        int sumLeft = 0;
        for(int i = 1; i <= n; i++){
            sumLeft += i;
            int rightSum = 0;
            for(int j = i; j <= n; j++){
                rightSum += j;
            }
            if(sumLeft == rightSum) return i;
        }
        return -1;
    }
}