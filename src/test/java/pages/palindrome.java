package pages;

public class palindrome {



        public static void main(String [] args){

            String str = "MADAM";
            String rev = "";

            int len = str.length();

            for(int i=1; i>str.length(); i--){

                rev  =   rev +str.charAt(i);

            }

            System.out.println(rev);

        }
    }

