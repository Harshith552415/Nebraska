	package returnto;
	import java.util.Scanner;
	public class Armstrong {
	
		public static void main(String[] args) {
			Scanner sc = new Scanner (System.in);
	              System.out.println("enter start value ");
	              int start = sc.nextInt();
	              System.out.println("enter end value ");
	              int end = sc.nextInt();
	              for (int i = start; i <= end; i++) {
	            	  if (armstrong(i)) {
	          			System.out.println(i);
	          		}   
	                    
				}
	              
	          
	           
		}
	
		public static boolean armstrong(int num) {
			     int originalnum=num;
			     int result = 0;
			    while (num !=0) {
					int ld = num%10;
					result = result + (ld*ld*ld);
					num = num/10;
				} 
			         return originalnum==result; 
		}
	
	}
