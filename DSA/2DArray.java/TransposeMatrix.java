

public class TransposeMatrix {


    public static void TransposeMat(int[][] Matrix){

        int row= Matrix.length;
        int col= Matrix[0].length;
        int[][] Trans=new int[col][row];

        for(int i=0; i<col; i++){
            for(int j=0; j<row; j++){
                Trans[j][i]=Matrix[i][j];
            }
        }
        for(int i=0; i<col; i++){
            for(int j=0; j<row; j++){
                //[j][iTrans]=Matrix[i][j];
                System.out.print(" "+Trans[i][j]);
            }
            System.out.println();
        }
        
        


    }
    public static void main(String[] args) {
        int[][] Matrix={                            // transpose indexes
                        {2,3,4}, // 00 01 02        // 00 10 20
                         {3,4,5},// 10 11 12        // 01 11 21
                        {6,7,8 } // 20 21 22       //  02 12 21
                    };

                    TransposeMat(Matrix);
    }
    
}
