public class TriPri {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();
		boolean b = ifprime(a);
		if(b) {
			System.out.println(a+" is a prime number :");
			
		}
		else {
			System.out.println(a+" Is not a prime : ");
		}
				
		
	}
	
	public static boolean ifprime(int a) {
		boolean m = true;
		for(int f =2;f<=a/2;f++) {
			System.out.println(f);
			if(a%f==0) {
				m=false;
			}
			
			
		}
		
		return m
		
	}
}