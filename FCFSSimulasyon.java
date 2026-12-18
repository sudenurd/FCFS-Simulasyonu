import java.util.Scanner;

public class FCFSSimulasyon {

    public static void main(String[] args) {
        Scanner oku = new Scanner(System.in);

        int n;
        System.out.println("İşlem sayısını giriniz: ");
        n = oku.nextInt();

        int[] gelis = new int[n];
        int[] calismaSuresi = new int[n];
        int[] beklemeSuresi = new int[n];
        int[] gecirilenSure = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.println((i + 1) + ". işleminizin geliş zamanını giriniz: ");
            gelis[i] = oku.nextInt();

            System.out.println((i + 1) + ". işleminizin çalışma süresini giriniz: ");
            calismaSuresi[i] = oku.nextInt();
        }

        int sure = 0;
        int topBekleme = 0;
        int topGecirilenSure = 0;

        // Bekleme ve dönüş zamanlarını hesaplar
        for (int i = 0; i < n; i++) {
            if (sure < gelis[i]) {
                sure = gelis[i];
            }

            beklemeSuresi[i] = sure - gelis[i];
            sure = sure + calismaSuresi[i];
            gecirilenSure[i] = beklemeSuresi[i] + calismaSuresi[i];

            topBekleme += beklemeSuresi[i];
            topGecirilenSure += gecirilenSure[i];
        }

        System.out.println("\nİşlem\tGeliş\tÇalışma Süresi\tBekleme Süresi\tGeçirilen Süre");
        for (int i = 0; i < n; i++) {
            System.out.println("P" + (i + 1) + "\t" + gelis[i] + "\t" + calismaSuresi[i] + "\t\t" 
                               + beklemeSuresi[i] + "\t\t" + gecirilenSure[i]);
        }

        System.out.println("\nOrtalama Bekleme Süresi: " + (double) topBekleme / n);
        System.out.println("Ortalama Bitirme Süresi: " + (double) topGecirilenSure / n);

        oku.close();
    }
}