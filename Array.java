import java.util.Arrays;

public class Array {
    public static void main(String[] arg){
        int[] numbers = new int[5];
        numbers[0] = 1;
        numbers[1] = 2;
        System.out.println(numbers); // array varible gives its reference not element in it rep = [ - array , I- int @ seperator and rest is reference id 
        System.out.println(Arrays.toString(numbers));
        int[] nums = {1,2,4,5,68,9,3,5};
        System.out.println(Arrays.toString(nums));
        System.out.println(numbers.length);
        Arrays.sort(nums);
        System.out.println(Arrays.toString(nums));
        System.out.println(nums.length);
        

    }
}
