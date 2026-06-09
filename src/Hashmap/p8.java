package Hashmap;

import javax.sound.midi.Soundbank;
import java.util.HashMap;
import java.util.Scanner;

public class p8
{
    static char firstNonRepeating(String str){
        HashMap<Character,Integer> map = new HashMap<>();

        for (int  i = 0;i<str.length();i++){
            char ch = str.charAt(i);
            if (map.containsKey(ch)){
                map.put(ch,map.get(ch) + 1);
            }else {
                map.put(ch,1);
            }
        }

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (map.get(ch) == 1) {
                return ch;
            }
        }

        return '\0';
    }

   static char firstRepeating(String str){

        HashMap<Character,Integer> map = new HashMap<>();

        for (int i = 0;i<str.length();i++){
            char ch = str.charAt(i);

            if (map.containsKey(ch)){
                map.put(ch,map.get(ch) + 1);
            }else {
                map.put(ch,1);
            }
        }

        for (int i = 0;i<str.length();i++){
            char ch = str.charAt(i);

            if (map.get(ch) > 1){
                return ch;
            }
        }

        return '\0';
   }


    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the string : ");
        String str = sc.nextLine();

        System.out.println("First non repeeating character : " + firstRepeating(str));
    }
}
