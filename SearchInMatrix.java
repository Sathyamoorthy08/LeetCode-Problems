class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int row = matrix.length,col = matrix[0].length;
        int low1 = 0,low2 = 0,high1 = matrix.length-1,high2 = matrix[0].length-1;
        while(low1<=high1)
        {
            int m1 = (low1 + high1)/2;
            if(matrix[m1][0]<=target && matrix[m1][high2]>=target)
            {
                low1= high1= m1;
                break;
            }
            else if(matrix[m1][0]>=target)
                high1 = m1-1;
            else low1=m1+1;
        }
        if(low1>high1)return false;
        while(low2<=high2)
        {
            int mid = (low2+high2)/2;
            if(matrix[low1][mid] == target) return true;
            else if(matrix[low1][mid]<target) low2 = mid+1;
            else high2 = mid-1; 
        }
        return false;
    }
}
