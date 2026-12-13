/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tubes_kasir_f2ker.db_connection;

import com.mycompany.tubes_kasir_f2ker.Services.ConnectionProvider;
import com.mycompany.tubes_kasir_f2ker.Services.PostgreSQLConnectionProvider;

/**
 *
 * @author attau
 */
public final class DatabaseConfig {

    private static final properties pr = new properties();

    private static final String URL = pr.db_url;

    private static final String USER = pr.db_username;

    private static final String PASSWORD = pr.db_password;

    private static final ConnectionProvider PROVIDER =
            createProvider();

    private DatabaseConfig() {}

    private static ConnectionProvider createProvider() {

        if (URL == null || USER == null || PASSWORD == null) {
            throw new IllegalStateException(
                "Konfigurasi Supabase belum lengkap!"
            );
        }

        return new PostgreSQLConnectionProvider(
                URL, USER, PASSWORD
        );
    }

    public static ConnectionProvider getConnectionProvider() {
        return PROVIDER;
    }
}

