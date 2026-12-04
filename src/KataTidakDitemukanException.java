/**
 * Exception khusus yang dilempar ketika kata yang dicari
 * tidak ada di kamus (hasil get() pada HashMap bernilai null).
 */
public class KataTidakDitemukanException extends Exception {

    public KataTidakDitemukanException(String message) {
        super(message);
    }
}
