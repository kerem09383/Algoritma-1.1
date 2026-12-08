public class Algoritma5 { 
     public static void main(String[]args) {
       // SORU:   Klavyeden girilen n sayısına göre; I 'den n 'e kadar tamsayıların toplamını (tl) I 'den n 'e kadar tek tamsayıların toplamını (t2 ) ve 2 'den n 'e kadar çift tamsayıların toplamını ( t3 ) hesaplayan program
      /* Scanner klavye = new Scanner(System.in);
        System.out.println("sayıyı giriniz:");
        int n = klavye.nextInt();
        int sayac = 1;
        
        int ctoplam = 0;
        int ttoplam = 0;        
        int toplam = ((n*(n+1))/2);
        
        System.out.println("1den  n ye kadar olan sayıların toplamı:" + toplam);
         while ( sayac <= n) { 
        	 if ( sayac%2 == 0) { 
        		  ctoplam = ctoplam + sayac;
        		  sayac++;
        	 } else { 
        		  ttoplam = sayac + ttoplam;
        		  sayac++;
        	  }
          } 
          System.out.println("1en n ye kadar olan çift sayıların  toplamı:" + ctoplam);
          System.out.println("1den n ye kadar olan tek sayıların toplamı:" + ttoplam);
// SORU:  Klavyeden girilen a sayısının, yine klavyeden girilen b sayısına tam bölünüp bölünmediğini veren program
        /*Scanner input = new Scanner(System.in);
        System.out.println("ilk sayıyı giriniz:");
        int sayi1 = input.nextInt();
        System.out.println("ikinci sayıyı giriniz:");
        int sayi2 = input.nextInt();
        
        if ( sayi1%sayi2 == 0 ) { 
        	System.out.println("sayı tam bölünür:");
        } else {
        	System.out.println(" sayı tam bölünmez:");
        }




       
     
     
     }
}
