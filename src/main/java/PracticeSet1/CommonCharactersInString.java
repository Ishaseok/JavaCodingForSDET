package PracticeSet1;

public class CommonCharactersInString {
    public static void main(String[] args) {

        String s1="abcde";
        String s2="aedif";
        String s3="heade";

        String common="";
       for(char c:s1.toCharArray()){  // converts  into a character array: ['a"b"c"d"e']
           if(s1.indexOf(c)!=-1 &&s2.indexOf(c)!=-1 && s3.indexOf(c)!=-1){
               common=common+c;
           }
       }

       System.out.println(common);
            }
        }


