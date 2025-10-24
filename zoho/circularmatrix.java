public class circularmatrix {
    public static void main(String[] args) {
        int[][] mat={
            {1,2,3,23},
            {4,5,6,3},
            {7,8,9,2}
        };
        int row=mat.length;
        int col=mat[0].length;
        int top=0,bottom=row-1;
        int left=0,right=col-1;
        while (top <= bottom && left <= right) {
            for (int j = left; j <= right; j++) {
                System.out.print(mat[top][j] + " ");
            }
            top++;
            for (int i = top; i <= bottom; i++) {
                System.out.print(mat[i][right] + " ");
            }
            right--;
            if (top <= bottom) {
                for (int j = right; j >= left; j--) {
                    System.out.print(mat[bottom][j] + " ");
                }
                bottom--;
            }
            if (left <= right) {
                for (int i = bottom; i >= top; i--) {
                    System.out.print(mat[i][left] + " ");
                }
                left++;
            }
        }
    }
}
