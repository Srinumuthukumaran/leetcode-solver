class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int i=0;
        int j = matrix.length * matrix[0].length -1;
        int n = matrix[0].length;
        while(i<=j){
            int mid = i+(j-i)/2;
            int a = mid/n;
            int b = mid%n;
            if(matrix[a][b] == target){
                return true;
            }
            else if(target<matrix[a][b]){
                j = mid-1;
            }
            else{
                i = mid + 1;
            }
        }
        return false;
    }
}