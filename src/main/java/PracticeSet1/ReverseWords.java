package PracticeSet1;

public class ReverseWords {

    public static void main(String[] args) {

        String s="Test Automation Central";
        String reversed="";
        String[] str=s.split(" ");
        for(int i= str.length-1;i>=0;i--){
            reversed=reversed+" "+str[i];
        }
        System.out.println(reversed);
    }
}
