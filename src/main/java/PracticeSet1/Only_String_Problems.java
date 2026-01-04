package PracticeSet1;

public class Only_String_Problems {
    public static void main(String[] args) {

        String s="Java is a Programming Language";
//String[]str= s.split(" ");
       String reversed="";
       for(int i= s.length()-1;i>=0;i--){

           reversed=reversed+ s.charAt(i);
       }
        System.out.println(reversed);
    }
}
