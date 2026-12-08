public class Algoritma2 {
   public static void main(String[]args) {
	// SORU: dışarıdan girilen yükseklik ve genliğe göre yıldızlarla kare yapan program.
		Scanner input = new Scanner(System.in);
		System.out.println("yükseklik:");
		int h = input.nextInt();
		System.out.println(" genlik:");
		int x = input.nextInt();
		for ( int sayac = 0; sayac < h; sayac++) {
			for ( int a = 1; a <= x; a++) { 
				if ( sayac == 0 || sayac == (h-1)) {
					System.out.print("*");
				} else if ( a == 1 || a == x) {
					System.out.print("*");
				} else { 
					  System.out.print(" ");} 
				   } System.out.println("");
		}
// SORU: cosx= 1 - x^2/2 + x^4/4 ( cosx: fonksiyonunu hesaplayan program)
		/*Scanner input = new Scanner(System.in);
		System.out.println("tabanı giriniz:");
		int n = input.nextInt();
		System.out.println(" üst değerini giriniz:");
		int x = input.nextInt();
		int fact = 1;
		double sum = 1;
		for ( int sayac = 0; sayac < x; sayac++) {
			for ( int a = 1; a <= 2*x; a++ ) {
			fact = fact*a;
		}if ( sayac%2 == 0) {
			double  pay = Math.powExact(n,sayac);
			double payda = fact;
			 sum = pay/payda;
		}
		}
		System.out.println("sonuc:" + sum );


   }
}
