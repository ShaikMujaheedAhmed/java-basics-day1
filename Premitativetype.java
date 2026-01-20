public class Premitativetype {
    public static void main(String[] arg){
        int x = 2;
        int y = x; 
        x = 3;
        System.out.println(y); // #y = 2 as x and y are independent of each other as complete diff location 

        byte age = 30;
        int viewsCount = 123_456_789;
        long viewsCounting = 3_123_456_789L;
        float price = 10.99F; //refer as double type so we use F at the end
        char letter = 'A';
        boolean isEligible = true;
    } 
}
