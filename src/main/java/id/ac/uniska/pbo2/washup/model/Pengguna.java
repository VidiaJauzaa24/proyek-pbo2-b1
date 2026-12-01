/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.washup.model;

/** Pengguna aplikasi. Kata sandi disimpan sebagai hash. */
public record Pengguna(int id, String username, String passwordHash, Peran peran) {
}

