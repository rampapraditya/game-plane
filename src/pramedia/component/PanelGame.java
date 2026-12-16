// Mendefinisikan nama paket (folder) tempat file Java ini berada
package pramedia.component;

// Mengimpor kelas Color untuk mengatur warna gambar/latar belakang
import java.awt.Color;
// Mengimpor kelas Graphics untuk menggambar komponen dasar
import java.awt.Graphics;
// Mengimpor kelas Graphics2D untuk fitur gambar 2D yang lebih halus dan canggih
import java.awt.Graphics2D;
// Mengimpor RenderingHints untuk mengatur kualitas render (seperti anti-aliasing)
import java.awt.RenderingHints;
// Mengimpor BufferedImage untuk membuat kanvas gambar sementara di memori (double buffering)
import java.awt.image.BufferedImage;
// Mengimpor JComponent sebagai dasar komponen UI Swing untuk papan permainan
import javax.swing.JComponent;

/**
 * Komentar dokumentasi pembuat kelas
 * @author RAMPA
 */
// Mendeklarasikan kelas PanelGame yang mewarisi sifat komponen JComponent
public class PanelGame extends JComponent {

    // Objek kuas 2D untuk menggambar elemen game ke dalam BufferedImage
    private Graphics2D g2;
    // Kanvas gambar di memori agar tampilan game tidak berkedip (flicker)
    private BufferedImage image;
    
    // Variabel untuk menyimpan lebar layar/panel game
    private int width;
    // Variabel untuk menyimpan tinggi layar/panel game
    private int height;
    // Thread terpisah agar proses game loop tidak membuat antarmuka (UI) hang/macet
    private Thread thread;
    // Penanda status apakah game loop sedang berjalan (true) atau berhenti (false)
    private boolean start = true;

    // Mengatur target kecepatan game menjadi 60 Frame Per Second (FPS)
    private final int FPS = 60;
    // Menghitung batas waktu maksimal per frame dalam nanodetik (1 detik = 1.000.000.000 ns)
    private final int TARGET_TIME = 1000000000 / FPS;

    // Method utama untuk menginisialisasi kanvas dan memulai jalannya game
    public void start() {
        // Mengambil ukuran lebar panel saat ini
        width = getWidth();
        // Mengambil ukuran tinggi panel saat ini
        height = getHeight();
        
        // Membuat gambar kosong di memori sesuai ukuran panel dengan dukungan transparansi (ARGB)
        image = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        // Mengambil objek Graphics2D dari image agar bisa mulai digambari
        g2 = image.createGraphics();
        // Mengaktifkan anti-aliasing agar garis dan tepian objek terlihat halus (tidak bergerigi)
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        // Mengatur interpolasi bilinear agar gambar yang diubah ukurannya tetap halus
        g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);

        // Membuat thread baru berisi logika perulangan utama game (game loop)
        thread = new Thread(() -> {
            // Terus mengulang proses selama variabel start bernilai true
            while (start) {
                // Mencatat waktu mulai satu siklus frame dalam nanodetik
                long startTime = System.nanoTime();
                // Memanggil method untuk menggambar latar belakang
                drawBackground();
                // Memanggil method untuk menggambar objek-objek di dalam game
                drawGame();
                // Menampilkan hasil gambar dari memori ke layar komponen
                render();
                // Menghitung total waktu yang dihabiskan untuk memproses frame ini
                long time = System.nanoTime() - startTime;
                // Mengecek apakah waktu proses lebih cepat daripada target waktu per frame
                if (time < TARGET_TIME) {
                    // Menghitung sisa waktu jeda dalam milidetik (dibagi 1.000.000) agar FPS stabil di 60
                    long var_sleep = (TARGET_TIME - time) / 1000000;
                    // Menidurkan thread sementara sesuai sisa waktu tersebut
                    sleep(var_sleep);
                }
                
            }
        });
        // Menjalankan thread game loop yang sudah dibuat
        thread.start();
    }

    // Method khusus untuk menggambar warna latar belakang game
    private void drawBackground() {
        // Mengatur warna kuas menjadi abu-abu gelap (RGB: 30, 30, 30)
        g2.setColor(new Color(30, 30, 30));
        // Menggambar persegi panjang penuh menutupi seluruh area panel sebagai background
        g2.fillRect(0, 0, width, height);
    }

    // Method khusus tempat meletakkan kode gambar pemain, musuh, peluru, dll.
    private void drawGame() {

    }

    // Method untuk memindahkan gambar dari memori (BufferedImage) ke layar fisik
    private void render() {
        // Mengambil objek Graphics langsung dari komponen PanelGame di layar
        Graphics g = getGraphics();
        // Menggambar seluruh isi BufferedImage ke koordinat (0, 0) panel
        g.drawImage(image, 0, 0, null);
        // Melepaskan resource sistem milik objek Graphics setelah selesai dipakai
        g.dispose();
    }

    // Method pembantu untuk menjeda thread sesuai durasi milidetik yang diberikan
    private void sleep(long speed) {
        try {
            // Menghentikan sementara eksekusi thread selama 'speed' milidetik
            Thread.sleep(speed);
        } catch (InterruptedException e) {
            // Menampilkan pesan error jika proses jeda thread terganggu secara tiba-tiba
            System.err.println(e.getMessage());
        }
    }
}
