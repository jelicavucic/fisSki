package org.etf.bp.fis.data.mysql;

import org.etf.bp.fis.data.TrkaDataAccess;
import org.etf.bp.fis.entity.*;

import java.sql.*;
import java.util.*;

public class MySQLTrkaDataAccess implements TrkaDataAccess {

    private Trka mapTrka(ResultSet rs) throws SQLException {
        Mjesto mj = new Mjesto(rs.getInt("idMjesto"), rs.getString("nazivMjesta"), rs.getString("drzava"));

        Sezona sez = new Sezona(rs.getInt("idSezona"), rs.getString("nazivSezone"),
                rs.getInt("godina"), rs.getDate("datumPocetkaSezone"), rs.getDate("datumZavrsetkaSezone"));

        Takmicenje tak = new Takmicenje(rs.getInt("idTakmicenje"), rs.getString("nazivTak"),
                rs.getDate("datumPocetka"), rs.getDate("datumZavrsetka"), mj, sez);

        Disciplina d = new Disciplina(rs.getInt("idDisciplina"), rs.getString("nazivDisc"), rs.getString("oznaka"));

        Staza st = new Staza(rs.getInt("idStaza"), rs.getString("nazivStaze"), mj,
                rs.getDouble("pocetnaVisina"), rs.getDouble("zavrsnaVisina"), rs.getDouble("duzina"));
        return new Trka(rs.getInt("idTrka"), tak, d, st, rs.getDate("datumTrke"));
    }

    private static final String SELECT_SQL = "SELECT * FROM pogled_detalji_trka";
    @Override
    public List<Trka> sveTrke() {
        List<Trka> lista = new ArrayList<>();
        Connection conn = null;
        try {
            conn = ConnectionPool.getInstance().getConnection();
            ResultSet rs = conn.prepareStatement(SELECT_SQL + " ORDER BY datumTrke DESC").executeQuery();
            while (rs.next())
                lista.add(mapTrka(rs));
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            ConnectionPool.getInstance().releaseConnection(conn);
        }
        return lista;
    }

    @Override
    public boolean dodajTrku(Trka t) {
        String sql = "INSERT INTO trka (datumTrke, TAKMICENJE_idTakmicenje, DISCIPLINA_idDisciplina, STAZA_idStaza) VALUES (?,?,?,?)";
        Connection conn = null;
        try {
            conn = ConnectionPool.getInstance().getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setDate(1, t.getDatumTrke() != null ? new java.sql.Date(t.getDatumTrke().getTime()) : null);
            ps.setInt(2, t.getTakmicenje().getIdTakmicenje());
            ps.setInt(3, t.getDisciplina().getIdDisciplina());
            ps.setInt(4, t.getStaza().getIdStaza());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            ConnectionPool.getInstance().releaseConnection(conn);
        }
    }

    @Override
    public List<Trka> trkeZaTakmicenje(int idTakmicenje) {
        List<Trka> lista = new ArrayList<>();
        Connection conn = null;
        try {
            conn = ConnectionPool.getInstance().getConnection();
            String sql = SELECT_SQL + " WHERE TAKMICENJE_idTakmicenje = ? ORDER BY datumTrke DESC";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, idTakmicenje);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                lista.add(mapTrka(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            ConnectionPool.getInstance().releaseConnection(conn);
        }
        return lista;
    }
    @Override
    public boolean azurirajTrku(Trka t) {
        String sql = "UPDATE trka SET datumTrke=?, TAKMICENJE_idTakmicenje=?, DISCIPLINA_idDisciplina=?, STAZA_idStaza=? WHERE idTrka=?";
        Connection conn = null;
        try {
            conn = ConnectionPool.getInstance().getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setDate(1, t.getDatumTrke() != null ? new java.sql.Date(t.getDatumTrke().getTime()) : null);
            ps.setInt(2, t.getTakmicenje().getIdTakmicenje());
            ps.setInt(3, t.getDisciplina().getIdDisciplina());
            ps.setInt(4, t.getStaza().getIdStaza());
            ps.setInt(5, t.getIdTrka());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            ConnectionPool.getInstance().releaseConnection(conn);
        }
    }

    @Override
    public boolean obrisiTrku(Trka t) {
        Connection conn = null;
        try {
            conn = ConnectionPool.getInstance().getConnection();
            PreparedStatement ps = conn.prepareStatement("DELETE FROM trka WHERE idTrka=?");
            ps.setInt(1, t.getIdTrka());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            ConnectionPool.getInstance().releaseConnection(conn);
        }
    }
}