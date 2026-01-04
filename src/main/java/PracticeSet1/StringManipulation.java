package PracticeSet1;

public class StringManipulation {
    public static void main(String[] args) {
        String s="The rains have started here";
        //String s1="The rains have started here";
        String s1="The rains Have started here";

        System.out.println(s.length());
        System.out.println(s.charAt(7));
        System.out.println(s.indexOf('a'));   //first occurance of a
        System.out.println(s.indexOf('a' ,s.indexOf('a')+1));//2nd occurance of a
        System.out.println(s.indexOf("have"));
        System.out.println(s.indexOf("hello"));//-1

        //String Comparison
        System.out.println(s.equals(s1));
        System.out.println(s.equalsIgnoreCase(s1));

    }
}
