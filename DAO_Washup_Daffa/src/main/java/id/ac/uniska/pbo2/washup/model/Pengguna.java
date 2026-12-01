package id.ac.uniska.pbo2.washup.model;

/** Pengguna aplikasi. Kata sandi disimpan sebagai hash. */
public record Pengguna(int id, String username, String passwordHash, Peran peran) {
}
