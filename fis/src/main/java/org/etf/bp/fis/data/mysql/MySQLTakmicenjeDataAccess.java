package org.etf.bp.fis.data.mysql;

import org.etf.bp.fis.entity.*;
import org.etf.bp.fis.data.TakmicenjeDataAccess;
import java.sql.*;
import java.util.*;

public class MySQLTakmicenjeDataAccess implements TakmicenjeDataAccess{

    private Takmicenje mapTakmicenje(ResultSet rs) throws SQLException{
        Mjesto m = new Mjesto(rs.getInt("idMjesto"), rs.getString("nazivMjesta"), rs.getString("drzava"));

        Sezona s = null;
        if(rs.getInt("idSezona") != 0) {
            s = new Sezona();
            s.setIdSezona(rs.getInt("idSezona"));
            s.setNaziv(rs.getString("nazivSezone"));
        }

        return new Takmicenje(rs.getInt("idTakmicenje"), rs.getString("naziv"), rs.getDate("datumPocetka"), rs.getDate("datumZavrsetka"), m, s);
    }

    private static final String SELECT_SQL =
            "SELECT t.idTakmicenje, t.naziv, t.datumPocetka, t.datumZavrsetka, " +
                    "m.idMjesto, m.naziv AS nazivMjesta, m.drzava, " +
                    "s.idSezona, s.naziv AS nazivSezone " +
                    "FROM takmicenje t " +
                    "JOIN mjesto m ON t.MJESTO_idMjesto=m.idMjesto " +
                    "LEFT JOIN sezona s ON t.SEZONA_idSezona=s.idSezona";

    @Override
    public List<Takmicenje> svaTakmicenja(){
        List<Takmicenje> lista = new ArrayList<>();
        Connection conn = null;
        try{
            conn = ConnectionPool.getInstance().getConnection();
            ResultSet rs = conn.prepareStatement(SELECT_SQL + " ORDER BY t.datumPocetka DESC").executeQuery();
            while(rs.next())
                lista.add(mapTakmicenje(rs));
        } catch(SQLException e){
            e.printStackTrace();
        } finally{
            ConnectionPool.getInstance().releaseConnection(conn);
        }
        return lista;
    }

    @Override
    public boolean dodajTakmicenje(Takmicenje t){
        String sql = "INSERT INTO takmicenje (naziv, datumPocetka, datumZavrsetka, MJESTO_idMjesto, SEZONA_idSezona) VALUES (?,?,?,?,?)";
        Connection conn = null;
        try{
            conn = ConnectionPool.getInstance().getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, t.getNaziv());
            ps.setDate(2, t.getDatumPocetka() != null ? new java.sql.Date(t.getDatumPocetka().getTime()) : null);
            ps.setDate(3, t.getDatumZavrsetka() != null ? new java.sql.Date(t.getDatumZavrsetka().getTime()) : null);
            ps.setInt(4, t.getMjesto().getIdMjesto());
            if(t.getSezona() != null) ps.setInt(5, t.getSezona().getIdSezona());
            else ps.setNull(5, java.sql.Types.INTEGER);
            return ps.executeUpdate() > 0;
        } catch(SQLException e){
            e.printStackTrace();
            return false;
        } finally {
            ConnectionPool.getInstance().releaseConnection(conn);
        }
    }

    @Override
    public boolean azurirajTakmicenje(Takmicenje t){
        String sql = "UPDATE takmicenje SET naziv=?, datumPocetka=?, datumZavrsetka=?, MJESTO_idMjesto=?, SEZONA_idSezona=? WHERE idTakmicenje=?";
        Connection conn = null;
        try{
            conn = ConnectionPool.getInstance().getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, t.getNaziv());
            ps.setDate(2, t.getDatumPocetka() != null ? new java.sql.Date(t.getDatumPocetka().getTime()) : null);
            ps.setDate(3, t.getDatumZavrsetka() != null ? new java.sql.Date(t.getDatumZavrsetka().getTime()) : null);
            ps.setInt(4, t.getMjesto().getIdMjesto());
            if(t.getSezona() != null) ps.setInt(5, t.getSezona().getIdSezona());
            else ps.setNull(5, java.sql.Types.INTEGER);
            ps.setInt(6, t.getIdTakmicenje());
            return ps.executeUpdate() > 0;
        } catch(SQLException e){
            e.printStackTrace();
            return false;
        } finally {
            ConnectionPool.getInstance().releaseConnection(conn);
        }
    }

    @Override
    public boolean obrisiTakmicenje(Takmicenje t){
        String sql = "DELETE FROM takmicenje WHERE idTakmicenje=?";
        Connection conn = null;
        try{
            conn = ConnectionPool.getInstance().getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, t.getIdTakmicenje());
            return ps.executeUpdate() > 0;
        } catch(SQLException e){
            e.printStackTrace();
            return false;
        } finally {
            ConnectionPool.getInstance().releaseConnection(conn);
        }
    }
}