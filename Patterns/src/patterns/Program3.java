package patterns;

public class Program3 {

	public static void main(String[] args) {
		int n=10;
		
		//M
		for(int i =0;i<n;i++) {
			for(int j=0;j<n;j++) 
			{
				if(j==0||j==n-1 || ((i==j)&&(i<n/2))|| ((j+i==n-1)&&(i<n/2)))	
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

		//N
		for(int i =0;i<n;i++) {
			for(int j=0;j<n;j++) 
			{
				if(j==0||j==n-1 || i==j)	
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
		
		//O
		for(int i =0;i<n;i++) {
			for(int j=0;j<n;j++) 
			{
				if((i==0 && j>0 && j<n-1) || (i==n-1 && j>0 && j<n-1) || (j==0 && i>0 && i<n-1) || (j==n-1 && i>0 && i<n-1))	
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
		
		//P
		for(int i =0;i<n;i++) {
			for(int j=0;j<n;j++) 
			{
				if(j==0 || (i==0 && j<n-1) || (j==n-1 && i>0 && i<n/2) || (i==n/2 && j<n-1))	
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
		
		//Q
		for(int i =0;i<n;i++) {
			for(int j=0;j<n;j++) 
			{
				if((i==n/4 && j>n/4 && j<3*n/4) || (i==3*n/4 && j>n/4 && j<3*n/4) || (j==n/4 && i>n/4 && i<3*n/4) || (j==3*n/4 && i>n/4 && i<3*n/4) || (i>n/2 && i==j))	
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
		
		//R
		for(int i =0;i<n;i++) {
			for(int j=0;j<n;j++) 
			{
				if(j==0 || (i==0 && j<n-1) || (j==n-1 && i>0 && i<n/2) || (i==n/2 && j<n-1) || (i>n/2 && (i==j)) )	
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
		
		//S
		for(int i =0;i<n;i++) {
			for(int j=0;j<n;j++) 
			{
				if((i==0 && j>0 && j<n-1) || (i==n-1 && j>0 && j<n-1) || (j==0 && i>0 && i<n/2) || (j==n-1 && i>n/2 && i<n-1) || (i==n/2 && j>0 && j<n-1))	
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
