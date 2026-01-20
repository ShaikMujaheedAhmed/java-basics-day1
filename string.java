public class string {
    public static void main(String[] arg){
        String message = "   hello world! " + " !!!";
        System.out.println(message.endsWith("!!!")); // boalean
        System.out.println(message.replace("!","*"));
        System.out.println(message.length());
        System.out.println(message.toUpperCase());
        System.out.println(message.indexOf("h"));
        System.out.println(message.trim()); //remove indents 

        String mess = "\"hello world\""; // ex1 use back slash(\) before special charactor
        System.out.println(mess);
        String mrs = " c:\\Windows\\.."; //ex2
        System.out.println(mrs);
    }
    
}
