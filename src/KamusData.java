import java.util.HashMap;

/**
 * Menyimpan data kamus Inggris -> Indonesia menggunakan HashMap.
 * Key   = kata Inggris (huruf kecil)
 * Value = arti dalam Bahasa Indonesia
 */
public class KamusData {

    // HashMap sebagai penyimpan kamus: pencarian rata-rata O(1)
    private final HashMap<String, String> kamus = new HashMap<>();

    public KamusData() {
        isiData();
    }

    /** Memasukkan pasangan key-value; key selalu disimpan huruf kecil. */
    private void tambah(String kata, String arti) {
        // put() mengembalikan value lama jika key sudah ada (berarti duplikat)
        String lama = kamus.put(kata.toLowerCase(), arti);
        if (lama != null) {
            System.err.println("Peringatan: key duplikat -> " + kata);
        }
    }

    /**
     * Mencari arti sebuah kata.
     * @throws KataTidakDitemukanException jika get() mengembalikan null
     */
    public String cari(String kata) throws KataTidakDitemukanException {
        // trim() buang spasi di awal/akhir, toLowerCase() agar tidak peka huruf besar/kecil
        String key = kata.trim().toLowerCase();

        // get() mengembalikan null jika key tidak ditemukan
        String arti = kamus.get(key);

        if (arti == null) {
            throw new KataTidakDitemukanException("Kata tidak ada di kamus");
        }
        return arti;
    }

    /** Jumlah kosakata yang tersimpan. */
    public int jumlahKata() {
        return kamus.size();
    }

    /** Mengisi 120 kosakata: 40 kata benda, 35 kata kerja, 30 kata sifat, 15 kata keterangan. */
    private void isiData() {
        // ===== Kata benda (40) =====
        tambah("book", "buku");
        tambah("house", "rumah");
        tambah("water", "air");
        tambah("food", "makanan");
        tambah("friend", "teman");
        tambah("family", "keluarga");
        tambah("school", "sekolah");
        tambah("teacher", "guru");
        tambah("student", "murid");
        tambah("car", "mobil");
        tambah("road", "jalan");
        tambah("city", "kota");
        tambah("village", "desa");
        tambah("river", "sungai");
        tambah("mountain", "gunung");
        tambah("tree", "pohon");
        tambah("flower", "bunga");
        tambah("sun", "matahari");
        tambah("moon", "bulan");
        tambah("star", "bintang");
        tambah("rain", "hujan");
        tambah("wind", "angin");
        tambah("fire", "api");
        tambah("earth", "bumi");
        tambah("sky", "langit");
        tambah("sea", "laut");
        tambah("table", "meja");
        tambah("chair", "kursi");
        tambah("door", "pintu");
        tambah("window", "jendela");
        tambah("computer", "komputer");
        tambah("phone", "telepon");
        tambah("money", "uang");
        tambah("time", "waktu");
        tambah("day", "hari");
        tambah("night", "malam");
        tambah("morning", "pagi");
        tambah("mother", "ibu");
        tambah("father", "ayah");
        tambah("child", "anak");

        // ===== Kata kerja (35) =====
        tambah("eat", "makan");
        tambah("drink", "minum");
        tambah("sleep", "tidur");
        tambah("walk", "berjalan");
        tambah("run", "berlari");
        tambah("read", "membaca");
        tambah("write", "menulis");
        tambah("speak", "berbicara");
        tambah("listen", "mendengarkan");
        tambah("see", "melihat");
        tambah("look", "memandang");
        tambah("buy", "membeli");
        tambah("sell", "menjual");
        tambah("open", "membuka");
        tambah("close", "menutup");
        tambah("give", "memberi");
        tambah("take", "mengambil");
        tambah("come", "datang");
        tambah("go", "pergi");
        tambah("learn", "belajar");
        tambah("teach", "mengajar");
        tambah("play", "bermain");
        tambah("work", "bekerja");
        tambah("think", "berpikir");
        tambah("love", "mencintai");
        tambah("help", "membantu");
        tambah("wait", "menunggu");
        tambah("sing", "menyanyi");
        tambah("dance", "menari");
        tambah("cook", "memasak");
        tambah("swim", "berenang");
        tambah("jump", "melompat");
        tambah("laugh", "tertawa");
        tambah("cry", "menangis");
        tambah("ask", "bertanya");

        // ===== Kata sifat (30) =====
        tambah("big", "besar");
        tambah("small", "kecil");
        tambah("good", "baik");
        tambah("bad", "buruk");
        tambah("beautiful", "indah");
        tambah("ugly", "jelek");
        tambah("hot", "panas");
        tambah("cold", "dingin");
        tambah("new", "baru");
        tambah("old", "tua");
        tambah("fast", "cepat");
        tambah("slow", "lambat");
        tambah("happy", "bahagia");
        tambah("sad", "sedih");
        tambah("easy", "mudah");
        tambah("difficult", "sulit");
        tambah("clean", "bersih");
        tambah("dirty", "kotor");
        tambah("long", "panjang");
        tambah("short", "pendek");
        tambah("high", "tinggi");
        tambah("low", "rendah");
        tambah("strong", "kuat");
        tambah("weak", "lemah");
        tambah("rich", "kaya");
        tambah("poor", "miskin");
        tambah("smart", "pintar");
        tambah("kind", "baik hati");
        tambah("heavy", "berat");
        tambah("light", "ringan");

        // ===== Kata keterangan (15) =====
        tambah("quickly", "dengan cepat");
        tambah("slowly", "dengan pelan");
        tambah("always", "selalu");
        tambah("never", "tidak pernah");
        tambah("often", "sering");
        tambah("sometimes", "kadang-kadang");
        tambah("here", "di sini");
        tambah("there", "di sana");
        tambah("today", "hari ini");
        tambah("tomorrow", "besok");
        tambah("yesterday", "kemarin");
        tambah("now", "sekarang");
        tambah("very", "sangat");
        tambah("together", "bersama-sama");
        tambah("carefully", "dengan hati-hati");
    }
}
