package patterns;

public class Program9 {

	public static void main(String[] args) {
		int [] a= new int []{10,20,30,40,};
	     int n = a.length;
		int [] b =new int[n];
		
		for (int i=0; i<n ; i++) {
			b[i]=a[i];
			System.out.print(b[i]+" ");
		}
	}

}
