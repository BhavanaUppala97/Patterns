package patterns;

public class Program2 {

	public static void main(String[] args) {
		int n=10;
		//G
		for(int i =0;i<n;i++) {
			
			for(int j=0;j<n;j++) 
			{
				if((i==0 && j>0 && j<n-1) || (j==0 && i>0 && i<n-1) || (i==(n-1) && j>0 && j<n-1)|| (j==n-1 && i>(n-1)/2 && i<n-1) || (i==(n-1)/2 && j>(n-1)/2 && j<n-1 ))		
				{
					System.out.print("*");
				}
				else{
					System.out.print(" ");
				}
			}
			System.out.println();
		}
		System.out.println();
		
		//H
		for(int i =0;i<n;i++) {
			for(int j=0;j<n;j++) 
			{
				if(j==0||j==n-1||i==(n-1)/2)		
				{
					System.out.print("*");
				}
				else{
					System.out.print(" ");
				}
			}
			System.out.println();
		}
		System.out.println();
		
		//I
		for(int i =0;i<n;i++) {
			for(int j=0;j<n;j++) 
			{
				if(i==0||i==n-1||j==(n-1)/2)		
				{
					System.out.print("*");
				}
				else{
					System.out.print(" ");
				}
			}
			System.out.println();
		}
		System.out.println();
		
		//J
		for(int i =0;i<n;i++) {
			for(int j=0;j<n;j++) 
			{
				if(i==0||j==(n-1)/2||((i==n-1)&&(j<(n-1)/2)))		
				{
					System.out.print("*");
				}
				else{
					System.out.print(" ");
				}
			}
			System.out.println();
		}
		System.out.println();
		
		//K
		for(int i =0;i<n;i++) {
			for(int j=0;j<n;j++) 
			{
				if(j==0||(i+j==(n-1)/2)||i-j==(n-1)/2)	
				{
					System.out.print("*");
				}
				else{
					System.out.print(" ");
				}
			}
			System.out.println();
		}
		System.out.println();
		
		//L
		for(int i =0;i<n;i++) {
			for(int j=0;j<n;j++) 
			{
				if(j==0||i==n-1)	
				{
					System.out.print("*");
				}
				else{
					System.out.print(" ");
				}
			}
			System.out.println();
		}
		System.out.println();
	}

}
