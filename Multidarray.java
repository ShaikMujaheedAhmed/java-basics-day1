import java.util.Arrays;

public class Multidarray {
    public static void main(String[] arg){
        int[][] numbers = new int[2][3];//matrix of 2 rows with 3 coloumns.
        numbers[0][0] = 1;
        System.out.println(Arrays.deepToString(numbers));
        int[][] nums= {{1,2,3},{1,2,3}};
        System.out.println(Arrays.deepToString(nums)); 


    }
}
