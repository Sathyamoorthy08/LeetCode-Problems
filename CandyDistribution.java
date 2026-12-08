class Solution {
    public int candyDistribution(int numAdults, int numChildren) {
        numChildren+=1;
        if(numChildren<=8 || numAdults+numChildren<=12)return 0;
        int time = 0;
        numAdults-=4;
        if(numAdults<0){numChildren+=numAdults;numAdults=0;}
        numChildren-=8;
        while(numChildren>0)
        {
            numAdults-=4;
            if(numAdults<0){numChildren+=numAdults;numAdults=0;}
            numChildren-=8;
            time+=5;
        }
        return time;
    }
}