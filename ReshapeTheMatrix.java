class ReshapeTheMatrix {
    public int[][] matrixReshape(int[][] mat, int r, int c) {
        int m=mat.length;
        int n=mat[0].length;
        if(m*n!=r*c)
        return mat;
        int index=0;
        int[][] result=new int[r][c];
        for(int i=0;i<mat.length;i++){
            for(int j=0;j<mat[0].length;j++){
                result[index/c][index%c]=mat[i][j];
                index++;
            }
        }
        return result;
    }
}