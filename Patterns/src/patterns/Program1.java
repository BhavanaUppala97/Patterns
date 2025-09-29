package patterns;

public class Program1 {

	public static void main(String[] args) {
		int n=10;
		//A
		for(int i =0;i<n;i++) {
			
			for(int j=0;j<n;j++) 
			{
				if((i==0 && j>0 && j<n-1)|| (j==0 && i>0)|| (j==(n-1) && i>0) ||(i==(n-1)/2))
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
		
		//B
		for(int i =0;i<n;i++) {
			
			for(int j=0;j<n;j++) 
			{
				if((i==0 && j<n-1) || j==0 || (j==(n-1) && i>0 && i<(n-1)/2) ||(i==(n-1)/2 && j<n-1) || (i==n-1 && j<n-1) || (j==n-1 && i>(n-1)/2 && i<n-1))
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
		
		//C
		for(int i =0;i<n;i++) {
			
			for(int j=0;j<n;j++) 
			{
				if((i==0 && j>0 && j<n-1)|| (j==0 && i>0 && i<n-1) || (i==(n-1) && j>0 && j<n-1))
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
		
		//D
		for(int i =0;i<n;i++) {
			
			for(int j=0;j<n;j++) 
			{
				if(j==0 || (i==0 && j<n-1) || (i==n-1 && j<n-1) || (j==n-1 && i!=n-1 && i!=0))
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
		
		//E
		for(int i =0;i<n;i++) {
			
			for(int j=0;j<n;j++) 
			{
				if(i==0|| j==0||(i==(n-1))||(i==(n-1)/2 && j<3*n/4))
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
		
		//F
		for(int i =0;i<n;i++) {
			
			for(int j=0;j<n;j++) 
			{
				if(i==0|| j==0||(i==(n-1)/2 && j<3*n/4))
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
