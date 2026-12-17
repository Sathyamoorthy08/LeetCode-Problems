class Solution {
    public int[][] findFarmland(int[][] land) {
        ArrayList<int[]> res = new ArrayList<>();
        for(int i=0;i<land.length;i++)
        {
            for(int j=0;j<land[0].length;j++)
            {
                if(land[i][j]==1)
                {
                    if((i>0 && land[i-1][j]!=1)||(i==0)){
                        res.add(farmland(land,i,j));
                        j = res.getLast()[3];
                    }
                }
            }
        }
        return res.toArray(new int[0][]);
    }
    int[] farmland(int[][] land,int row,int col)
    {
        int i=row,j=col;
        while(i<land.length && land[i][j]==1) i++;
        i--;
        while(j<land[0].length && land[i][j]==1)j++;
        j--;
        return new int[]{row,col,i,j};
    }
}