/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tubes_kasir_f2ker.Services;

import com.mycompany.tubes_kasir_f2ker.model.KategoriItem;
import java.util.List;

/**
 *
 * @author attau
 */
public interface KategoriReader {
    List<KategoriItem> getAllKategori();
    List<KategoriItem> searchKategori(String keyword);
    int getIdByNama(String namaKategori);

    static KategoriReader from(KategoriService service) {
        return new KategoriReader() {
            @Override public List<KategoriItem> getAllKategori() { return service.getAllKategori(); }
            @Override public List<KategoriItem> searchKategori(String keyword) { return service.searchKategori(keyword); }
            @Override public int getIdByNama(String namaKategori) { return service.getIdByNama(namaKategori); }
        };
    }
}
