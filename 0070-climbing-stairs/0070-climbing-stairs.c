int climbStairs(int n) {

    if (n ==1 || n ==2 ) return n;
    int prev1 = 1;
    int prev2 = 2;
    int res;
    for (int i = 3; i <= n; i++){
        res = prev1 + prev2;
        prev1 = prev2;
        prev2 = res;
    }
    return res;
    
}