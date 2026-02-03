//Lab Task 03: Decryption Process

   public class LabTask3 {

    public static Integer[] decryptMatrix(Integer[][] matrix) {
       

        int rows = matrix.length;
        int cols = matrix[0].length;

      
        Integer[] colSums = new Integer[cols];
        for (int j = 0; j < cols; j++) {
            int sum = 0;
            for (int i = 0; i < rows; i++) {
                sum += matrix[i][j];
            }
            colSums[j] = sum;
        }

       
        Integer[] decrypted = new Integer[cols - 1];
        for (int i = 0; i < cols - 1; i++) {
            decrypted[i] = colSums[i + 1] - colSums[i];
        }

        return decrypted;
    }
        

    

    //DO NOT CHANGE ANY DRIVER CODE BELOW THIS LINE
    public static void main(String[] args){
        Integer[][] matrix = {
            {1,3,1},
            {6,4,2},
            {5,1,7},
            {9,3,3},
            {8,5,4}
        };
        System.out.println("Given Matrix: ");
        Arr.print2D(matrix);
        System.out.println("\nExpected Output:\n[ -13 1 ]");
        Integer[] returned_val_1 = decryptMatrix( matrix );
        System.out.print("\nYour Output:\n");
        Arr.print(returned_val_1);

    }
}