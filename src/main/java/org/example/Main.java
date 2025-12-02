package org.example;

import org.testng.annotations.Test;

import java.util.Arrays;
import java.util.Collections;

public class Main {
    public static void main(String[] args) {
        //System.out.println();
       // System.out.println("#nuh%tim$");

        System.out.println(reverse("#mit%hun$"));

    }

    public static String reverse(String s){
        int L=0;

        int R=s.length()-1;
        char[] carr=s.toCharArray();

        while (L<R){
            int lowerLimit='a';
            int upperLimit='z';
           if (lowerLimit<=carr[L] && carr[L]<=upperLimit){
             if (lowerLimit<=carr[R] && carr[R]<=upperLimit){

                 char temp=carr[L];
                  carr[L]=carr[R];
                  carr[R]=temp;
                  L++;
                  R--;
               } else {
             R--;
             }
           }else {

             L++;
           }


        }

        return String.valueOf(carr);




    }


    @Test
    public void reverseOnlySpecialChars(){
        String input ="M1! I2@ T3# H$ U5% N6^";
        System.out.println("input :"+input);
        char[] carr= input.toCharArray();
        int L=0;
        int R=carr.length-1;
        while (L<R){
            if(Character.isLetterOrDigit(carr[L])){
               L++;
            }else if (Character.isLetterOrDigit(carr[R])){
                R--;
            }else {
                char temp=carr[L];
                carr[L]=carr[R];
                carr[R]=temp;
                L++;
                R--;
            }
        }

        System.out.println(new String(carr));

         L=0;
         R=carr.length-1;
        while (L<R){
            if(!Character.isDigit(carr[L])){
               L++;
            }else if (!Character.isDigit(carr[R])){
               R--;
            }else {
                char temp=carr[L];
                carr[L]=carr[R];
                carr[R]=temp;
                L++;
                R--;
            }
        }

        System.out.println(new String(carr));

        L=0;
        R=carr.length-1;
        while (L<R){
            if(!Character.isLetter(carr[L])){
               L++;
            }else if (!Character.isLetter(carr[R])){
               R--;
            }else {
                char temp=carr[L];
                carr[L]=carr[R];
                carr[R]=temp;
                L++;
                R--;
            }
        }

        System.out.println(new String(carr));
/*
* input :M1! I2@ T3# H4$ U5% N6^
M1^ I2% T3$ H4# U5@ N6!
M6^ I5% T4$ H3# U2@ N1!
N6^ U5% H4$ T3# I2@ M1!*/

    }

    @Test
    public void reversewordinSentenc(){
        String input="abc def ghi";
        String[] arr=input.split(" ");
        StringBuilder sb= new StringBuilder();
        StringBuilder sb1= new StringBuilder();
        for (int i=arr.length-1;i>=0;i--){
            StringBuilder sb2= new StringBuilder(arr[i]).reverse();
            sb.append(sb2).append(" ");
            sb1.append(arr[i]).append(" ");

        }
        System.out.println(sb);
        System.out.println(sb1);
    }
    @Test
    public void reverseonlyconsonants(){
        String input="abc def ghi";
        String[] arr=input.split(" ");
        StringBuilder sb= new StringBuilder();
        StringBuilder sb1= new StringBuilder();
        for (int i=arr.length-1;i>=0;i--){
            StringBuilder sb2= new StringBuilder(arr[i]).reverse();
            sb.append(sb2).append(" ");
            sb1.append(arr[i]).append(" ");

        }
        System.out.println(sb);
        System.out.println(sb1);
    }


    @Test
    public void reverseEachWordInSentence(){
        String input="abc def ghi";
        String[] words=input.split(" ");
        StringBuilder sb=new StringBuilder();

        for (String w:words){
            sb.append(new StringBuilder(w).reverse()).append(" ");
        }
        System.out.println(sb);

    }

}