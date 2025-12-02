import java .util.Scanner;
public class SumMatrix {
    public static void main (String[] args) {
        Scanner scanner = new Scanner(System.in);

       
        int rows = 4;

      
        int cols = 4;

        int[][] matrix = new int[rows][cols];
        int sum = 0;

        System.out.println("Enter a 4-by-4 matrix (row by row):");

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                matrix[i][j] = scanner.nextInt();
                sum += matrix[i][j];
            }
        }

        System.out.println("The sum of all elements in the matrix is: " + sum);
        scanner.close();
    }

}