
package id.ac.uniska.pbo2.washup.dao;

/**
 * Exception untuk kegagalan akses database.
 */
public class DataAksesException extends RuntimeException {

    public DataAksesException(String pesan) {
        super(pesan);
    }

    public DataAksesException(String pesan, Throwable penyebab) {
        super(pesan, penyebab);
    }
}
