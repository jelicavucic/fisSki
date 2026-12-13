package org.etf.bp.fis.data.mysql;

import org.etf.bp.fis.data.StazaDataAccess;
import org.etf.bp.fis.entity.*;
import org.etf.bp.fis.data.NacijaDataAccess;
import java.sql.*;
import java.util.*;

public class MySQLStazaDataAccess implements StazaDataAccess {

    private Staza mapStaza(ResultSet rs) throws SQLException{
        Mjesto m = new Mjesto(rs.getInt("idMjesto"), rs.getString("nazivMjesta"), rs.getString("drzava"));
        return new Staza(rs.getInt("idStaza"), rs.getString("naziv"), m,
                rs.getDouble("pocetnaVisina"), rs.getDouble("zavrsnaVisina"), rs.getDouble("duzina"));
    }

    private static final String SELECT_SQL =
            "SELECT s.idStaza, s.naziv, s.pocetnaVisina, s.zavrsnaVisina, s.visinskaRazlika, s.duzina, " +
                    "m.idMjesto, m.naziv AS nazivMjesta, m.drzava FROM staza s JOIN mjesto m ON s.MJESTO_idMjesto=m.idMjesto";

    @Override
    public List<Staza> sveStaze(){
        List<Staza> lista = new ArrayList<>();
        Connection conn = null;
        try{
            conn = ConnectionPool.getInstance().getConnection();
            ResultSet rs = conn.prepareStatement(SELECT_SQL + " ORDER BY s.naziv ASC").executeQuery();
            while(rs.next())
                lista.add(mapStaza(rs));
        } catch(SQLException e){
            e.printStackTrace();
        } finally{
            ConnectionPool.getInstance().releaseConnection(conn);
        }
        return lista;
    }

    @Override
    public boolean dodajStazu(Staza s){
        String sql = "INSERT INTO staza (naziv, pocetnaVisina, zavrsnaVisina, visinskaRazlika, duzina, MJESTO_idMjesto) VALUES (?,?,?,?,?,?)";
        Connection conn = null;
        try{
            conn = ConnectionPool.getInstance().getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, s.getNaziv());
            ps.setDouble(2, s.getPocetnaVisina());
            ps.setDouble(3, s.getZavrsnaVisina());
            ps.setDouble(4, s.getVisinskaRazlika());
            ps.setDouble(5, s.getDuzina());
            ps.setInt(6, s.getMjesto().getIdMjesto());
            return ps.executeUpdate() > 0;
        } catch(SQLException e){
            e.printStackTrace();
            return false;
        } finally {
            ConnectionPool.getInstance().releaseConnection(conn);
        }
    }

    @Override
    public boolean obrisiStazu(Staza s){
        String sql = "DELETE FROM staza WHERE idStaza=?";
        Connection conn = null;
        try{
            conn = ConnectionPool.getInstance().getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, s.getIdStaza());
            return ps.executeUpdate() > 0;
        } catch(SQLException e){
            e.printStackTrace();
            return false;
        } finally {
            ConnectionPool.getInstance().releaseConnection(conn);
        }
    }

    @Override
    public boolean azurirajStazu(Staza s){
        String sql = "UPDATE staza SET naziv=?, pocetnaVisina=?, zavrsnaVisina=?, visinskaRazlika=?, duzina=?, MJESTO_idMjesto=? WHERE idStaza=?";
        Connection conn = null;
        try{
            conn = ConnectionPool.getInstance().getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, s.getNaziv());
            ps.setDouble(2, s.getPocetnaVisina());
            ps.setDouble(3, s.getZavrsnaVisina());
            ps.setDouble(4, s.getVisinskaRazlika());
            ps.setDouble(5, s.getDuzina());
            ps.setInt(6, s.getMjesto().getIdMjesto());
            ps.setInt(7, s.getIdStaza());
            return ps.executeUpdate() > 0;
        } catch(SQLException e){
            e.printStackTrace();
            return false;
        } finally{
            ConnectionPool.getInstance().releaseConnection(conn);
        }
    }

    @Override
    public List<Staza> stazaZaMjesto(int idMjesto){
        List<Staza> lista = new ArrayList<>();
        Connection conn = null;
        try{
            conn = ConnectionPool.getInstance().getConnection();
            // ISPRAVLJENO: Dodat razmak ispred WHERE
            PreparedStatement ps= conn.prepareStatement(SELECT_SQL + " WHERE s.MJESTO_idMjesto=?");
            ps.setInt(1, idMjesto);
            ResultSet rs = ps.executeQuery();
            // ISPRAVLJENO: Promijenjeno iz if u while
            while(rs.next())
                lista.add(mapStaza(rs));
        } catch(SQLException e){
            e.printStackTrace();
        } finally {
            ConnectionPool.getInstance().releaseConnection(conn);
        }
        return lista;
    }

    @Override
    public Staza staza(int idStaza){
        Connection conn = null;
        try{
            conn = ConnectionPool.getInstance().getConnection();
            PreparedStatement ps = conn.prepareStatement(SELECT_SQL + " WHERE idStaza=?");
            ps.setInt(1, idStaza);
            ResultSet rs = ps.executeQuery();
            if(rs.next())
                return mapStaza(rs);
        } catch(SQLException e){
            e.printStackTrace();
        } finally {
            ConnectionPool.getInstance().releaseConnection(conn);
        }
        return null;
    }
}