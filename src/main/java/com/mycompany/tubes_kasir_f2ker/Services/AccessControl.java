/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tubes_kasir_f2ker.Services;
import java.util.*;

/**
 *
 * @author attau
 */


public final class AccessControl {

    public enum FiturAkses { KELOLA_PRODUK, KELOLA_KATEGORI, KELOLA_USER, BUAT_TRANSAKSI }

    private static final Map<String, Set<FiturAkses>> IZIN = new HashMap<>();

    static {
        daftarkan("super_admin", EnumSet.allOf(FiturAkses.class));
        daftarkan("admin", EnumSet.of(FiturAkses.KELOLA_PRODUK, FiturAkses.KELOLA_KATEGORI));
        daftarkan("kasir", EnumSet.of(FiturAkses.BUAT_TRANSAKSI));
    }

    private AccessControl() {}

    public static void daftarkan(String role, Set<FiturAkses> fitur) {
        Set<FiturAkses> salinan = EnumSet.noneOf(FiturAkses.class);
        salinan.addAll(fitur);
        IZIN.put(role, salinan);
    }

    public static boolean boleh(String role, FiturAkses fitur) {
        if (role == null || fitur == null) return false;
        return IZIN.getOrDefault(role, Collections.emptySet()).contains(fitur);
    }
}
