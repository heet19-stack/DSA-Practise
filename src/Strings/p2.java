package Strings;

public class p2
{
    static void revese(String str){
        String rev = "";
        for (int i = str.length()-1;i>=0;i--){
            char ch = str.charAt(i);
            rev = rev + ch;
        }
    }

    public static void main(String[] args) {
        String lang1 = "Java";
        String lang2 = "Java";

        String lang3 = new String("Java");
        String lang4 = new String("Java");

//        System.out.println(lang3.equals(lang4));

        String name = "Heet";

        for (int i = 0;i<name.length();i++){
            System.out.println(name.charAt(i));
        }


    }
}
