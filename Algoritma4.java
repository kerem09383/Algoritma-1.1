public class Algoritma4 { 
     public static void main(String[]args) {
// SORU: dik üçgen şeklinde yıldızlar yazdırmak
        
		Scanner input = new Scanner(System.in);
		System.out.print("n değerini giriniz:");
		int n = input.nextInt();
		     for( int sayac = 0; sayac < n; sayac++) { 
		    	 for ( int x = 1; x <= sayac; x++) { 
		    		 System.out.print("*");
		     }
		    System.out.println("*");
	     }
// SORU: dışarıdan girilen sayı ile o sayı kendisi ile çarpımı kadar yıldız yazdıran program
		/*Scanner input = new Scanner(System.in);
		System.out.println("n değerini giriniz:");
		int N = input.nextInt();
		for ( int sayac = 1; sayac <=N; sayac++) { 
			for ( int x = 1; x <= N; x++) {
				System.out.print("*");
			}System.out.println("*");
		}

       

       





       
     }
}
