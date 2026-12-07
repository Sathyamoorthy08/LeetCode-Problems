class Solution {
    public int countGoodNumbers(long n) {
       long mod = 1_000_000_007; 
       long pairs = n/2;
       long count = power(20,pairs);
       if(n%2 == 1){
        count = (count*5)%mod;
       }
       return (int) count;    
    }
    private long power(long base,long exp){
        long result = 1;
        long MOD = 1_000_000_007; 
        while(exp>0){
            if(exp % 2 ==1){
                result = (result*base) % MOD;
            }
            base = (base*base)%MOD;
            exp/=2;
        }
        return result;
    }
}
