public class Algoritma1 { 
     public static void main(String[]args) {
     // SORU: klavyeden sınav notu girilecek 0-1 arası ve ort hesaplanacak 0-100 den fazla grilirse program
		Scanner input = new Scanner(System.in);
		int n = 0;
		int sayac = -1;
		int sum = 0;
		while ( 0 <= n && n <= 100) {
			sum = sum + n;
			sayac++;
			System.out.println("sınav notunu giriniz:"); 
			n = input.nextInt();
    }
     double ort = (double) sum/sayac; 
		System.out.println("ortalama:" + ort);
     
       
       // SORU: a^b işlemini sonucunu  math.pow kullanmadan bulan program
		/*Scanner input = new Scanner(System.in);
		System.out.println("tabanı giriniz:");
		int a = input.nextInt();
		System.out.println("üst giriniz:");
		int b = input.nextInt();
		int sum = 1;
		for (int sayac = 1; sayac <= b; sayac++) {
			 sum = sum *a;
			
		}
		System.out.println("sonuc= " + sum);
     
     
     
     }
}
