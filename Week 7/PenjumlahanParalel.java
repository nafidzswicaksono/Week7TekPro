import java.util.Scanner;

public class PenjumlahanParalel{
    private static long hasil = 0;

    public static void main(String[] args) throws InterruptedException{
        Scanner scan = new Scanner(System.in);

        System.out.println("Jumlah thread: ");
        int thread = scan.nextInt();

        System.out.println("Angka akhir: ");
        int angka_akhir = scan.nextInt();

        int pembagian = angka_akhir/thread;

        Thread[] threads = new Thread[thread];

        for(int i = 0; i < thread; i++){
            int start = (i*pembagian) + 1;
            int end   = (i == thread - 1) ? angka_akhir : (i + 1) * pembagian;
            int threadNum = i + 1;

            threads[i] = new Thread(() -> {
                long hasilParsial = 0;
                for (int j = start; j <= end; j++) {
                    hasilParsial += j;
                }

                System.out.println("Thread-" + threadNum + 
                    " menjumlahkan " + start + " - " + end + 
                    " → Hasil Parsial: " + hasilParsial);

                synchronized (PenjumlahanParalel.class) {
                    hasil += hasilParsial;
                }
            });

            threads[i].start();
        }

        for (int i = 0; i < thread; i++) {
            threads[i].join();
        }

        System.out.println("─────────────────────────────────");
        System.out.println("Hasil Akhir: " + hasil);
    }
}