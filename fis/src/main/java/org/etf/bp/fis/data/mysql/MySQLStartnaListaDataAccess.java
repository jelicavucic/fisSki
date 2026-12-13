package org.etf.bp.fis.data.mysql;

import org.etf.bp.fis.data.StartnaListaDataAccess;
import org.etf.bp.fis.entity.*;

import java.sql.*;
import java.util.*;

public class MySQLStartnaListaDataAccess implements StartnaListaDataAccess {

    @Override
    public List<StartnaLista> startnaListaZaTrku(int idTrka) {
        List<StartnaLista> lista = new ArrayList<>();
        String sql =
                "SELECT sl.TRKA_idTrka, sl.startniBroj, " +
                        "s.fisCode, s.ime, s.prezime, s.pol, s.aktivan, " +
                        "n.idNacija, n.kod, n.naziv AS nazivNacije " +
                        "FROM startna_lista sl " +
                        "JOIN skijas s ON sl.SKIJAS_fisCode = s.fisCode " +
                        "JOIN nacija n ON s.NACIJA_idNacija = n.idNacija " +
                        "WHERE sl.TRKA_idTrka = ? " +
                        "ORDER BY sl.startniBroj ASC";
        Connection conn = null;
        try {
            conn = ConnectionPool.getInstance().getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, idTrka);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Nacija n = new Nacija(rs.getInt("idNacija"), rs.getString("kod"), rs.getString("nazivNacije"));
                Skijas sk = new Skijas(rs.getInt("fisCode"), rs.getString("ime"), rs.getString("prezime"),
                        null, rs.getString("pol"), rs.getBoolean("aktivan"), n);

                Trka t = new Trka();
                t.setIdTrka(idTrka);

                StartnaLista sl = new StartnaLista(t, sk, rs.getInt("startniBroj"));
                lista.add(sl);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            ConnectionPool.getInstance().releaseConnection(conn);
        }
        return lista;
    }

    @Override
    public boolean dodajNaStartnuListu(StartnaLista stavka) {
        String sql = "INSERT INTO startna_lista (TRKA_idTrka, SKIJAS_fisCode, startniBroj) VALUES (?,?,?)";
        Connection conn = null;
        try {
            conn = ConnectionPool.getInstance().getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, stavka.getTrka().getIdTrka());
            ps.setInt(2, stavka.getSkijas().getFisCode());
            ps.setInt(3, stavka.getStartniBroj());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            ConnectionPool.getInstance().releaseConnection(conn);
        }
    }

    @Override
    public boolean obrisiSaStartneListe(StartnaLista stavka) {
        String sql = "DELETE FROM startna_lista WHERE TRKA_idTrka=? AND SKIJAS_fisCode=?";
        Connection conn = null;
        try {
            conn = ConnectionPool.getInstance().getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, stavka.getTrka().getIdTrka());
            ps.setInt(2, stavka.getSkijas().getFisCode());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            ConnectionPool.getInstance().releaseConnection(conn);
        }
    }
}