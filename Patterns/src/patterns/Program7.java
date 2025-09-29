package patterns;

public class Program7 {

	public static void main(String[] args) {
		int n = 10;

        for (int i = 0; i < n; i++) 
        {
            for (int j = 0; j < n; j++) 
            {
                if (i >= n / 2) 
                { 
                    if (j <= i - n / 2 || j >= n - 1 - (i - n / 2)) 
                    {
                        System.out.print("*");
                    } else {
                        System.out.print(" ");
                    }
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }

}
