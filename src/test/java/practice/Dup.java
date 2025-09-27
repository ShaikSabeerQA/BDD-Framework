package practice;

public class Dup {
    public static void main(String[] args) {
        String s = "sucess";
        char[] a = s.toCharArray();
        int count ;
        for(int i = 0; i < a.length; i++)
        {
            count = 1;
            if(a[i] != '0')
            { // corrected here
                for(int j = i + 1; j < a.length; j++) 
                {
                    if(a[i] == a[j]) 
                    {
                        count++;
                       a[j] = '0' ;// marking duplicate
                    }
                }
                if(count > 1)
                {
                    System.out.println(a[i]);
                }
            }
        }
    }
}
