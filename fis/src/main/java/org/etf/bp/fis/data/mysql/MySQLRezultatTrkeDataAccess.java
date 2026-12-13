package org.etf.bp.fis.data.mysql;

import org.etf.bp.fis.data.RezultatTrkeDataAccess;
import org.etf.bp.fis.entity.*;

import java.util.*;
import java.sql.*;

public class MySQLRezultatTrkeDataAccess implements RezultatTrkeDataAccess {

    private static final String SELECT_SQL = "SELECT * FROM pogled_rezultati_skijasa";

    private RezultatTrke mapRezultat(ResultSet rs, int idTrka) throws SQLException {
        Nacija n = new Nacija(rs.getInt("idNacija"), rs.getString("kod"), rs.getString("nazivNacije"));
        Skijas sk = new Skijas(rs.getInt("fisCode"), rs.getString("ime"), rs.getString("prezime"),
                null, rs.getString("pol"), rs.getBoolean("aktivan"), n);

        Trka t = new Trka();
        t.setIdTrka(idTrka);

        return new RezultatTrke(
                t, sk,
                rs.getTime("ukupnoVrijeme"),
                rs.getInt("plasman"),
                rs.getInt("bodovi"),
                rs.getString("status")
        );
    }

    @Override
    public List<RezultatTrke> rezultatiZaTrku(int idTrka) {
        List<RezultatTrke> lista = new ArrayList<>();
        String sql = SELECT_SQL + " WHERE TRKA_idTrka=? ORDER BY plasman ASC";
        Connection conn = null;
        try {
            conn = ConnectionPool.getInstance().getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, idTrka);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                lista.add(mapRezultat(rs, idTrka));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            ConnectionPool.getInstance().releaseConnection(conn);
        }
        return lista;
    }

    @Override
    public boolean dodajRezultat(RezultatTrke rt) {
        String sql = "INSERT INTO rezultat_trke (ukupnoVrijeme, plasman, bodovi, status, TRKA_idTrka, SKIJAS_fisCode) VALUES (?,?,?,?,?,?)";
        Connection conn = null;
        try {
            conn = ConnectionPool.getInstance().getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            if ("KLASIFIKOVAN".equals(rt.getStatus())) {
                ps.setTime(1, rt.getUkupnoVrijeme());
                ps.setInt(2, rt.getPlasman());
            } else {
                ps.setNull(1, Types.TIME);
                ps.setNull(2, Types.INTEGER);
            }

            ps.setInt(3, rt.getBodovi());
            ps.setString(4, rt.getStatus());
            ps.setInt(5, rt.getTrka().getIdTrka());
            ps.setInt(6, rt.getSkijas().getFisCode());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            ConnectionPool.getInstance().releaseConnection(conn);
        }
    }

    @Override
    public boolean azurirajRezultat(RezultatTrke rt) {
        String sql = "UPDATE rezultat_trke SET ukupnoVrijeme=?, plasman=?, bodovi=?, status=? WHERE TRKA_idTrka=? AND SKIJAS_fisCode=?";
        Connection conn = null;
        try {
            conn = ConnectionPool.getInstance().getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            if ("KLASIFIKOVAN".equals(rt.getStatus())) {
                ps.setTime(1, rt.getUkupnoVrijeme());
                ps.setInt(2, rt.getPlasman());
            } else {
                ps.setNull(1, Types.TIME);
                ps.setNull(2, Types.INTEGER);
            }

            ps.setInt(3, rt.getBodovi());
            ps.setString(4, rt.getStatus());
            ps.setInt(5, rt.getTrka().getIdTrka());
            ps.setInt(6, rt.getSkijas().getFisCode());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            ConnectionPool.getInstance().releaseConnection(conn);
        }
    }

    @Override
    public boolean obrisiRezultat(RezultatTrke rt) {
        String sql = "DELETE FROM rezultat_trke WHERE TRKA_idTrka=? AND SKIJAS_fisCode=?";
        Connection conn = null;
        try {
            conn = ConnectionPool.getInstance().getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, rt.getTrka().getIdTrka());
            ps.setInt(2, rt.getSkijas().getFisCode());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            ConnectionPool.getInstance().releaseConnection(conn);
        }
    }
}