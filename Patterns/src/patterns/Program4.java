package patterns;

public class Program4 {

	public static void main(String[] args) {
		int n=10;
		
		//T
		for(int i =0;i<n;i++) {
			for(int j=0;j<n;j++) 
			{
				if(i==0 || j==(n-1)/2)	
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
		
		//U
		for(int i =0;i<n;i++) {
			for(int j=0;j<n;j++) 
			{
				if((i==n-1 && j>0 && j<n-1) || (j==0 && i<n-1) || (j==n-1 && i<n-1))	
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
		
		//V
		for(int i =0;i<n;i++) {
			for(int j=0;j<n;j++) 
			{
				if((i==j && j<n/2) || (i+j ==n-1 && i<n/2))	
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
		
		//W
		for(int i =0;i<n;i++) {
			for(int j=0;j<n;j++) 
			{
				if(j==0 || j==n-1 || (i+j==n-1 && i>(n-1)/2) || (i==j && i>(n-1)/2) )	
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
		
		//X
		for(int i =0;i<n;i++) {
			for(int j=0;j<n;j++) 
			{
				if(i+j==n-1 || i==j  )	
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
		
		//Y
		for(int i =0;i<n;i++) {
			for(int j=0;j<n;j++) 
			{
				if((i==j && j<n/2) || (i+j==n-1))	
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
		
		//Z
		for(int i =0;i<n;i++) {
			for(int j=0;j<n;j++) 
			{
				if(i==0 || i==n-1 || (i+j==n-1))	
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
