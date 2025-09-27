package practice;

public class poly {

    public static void main(String[] args) {

        String s = "i am in hyderabad";
        String[] a = s.split(" ");

        for (String word : a) 
        {
            for (int i = word.length() - 1; i >= 0; i--) 
            {
                System.out.print(word.charAt(i));
            }
            
            System.out.print(" "); // To move to next line after each word
        }
    }
}
