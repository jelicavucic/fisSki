package org.etf.bp.fis.data.mysql;

import org.etf.bp.fis.entity.*;
import org.etf.bp.fis.data.SkijasDataAccess;
import java.sql.*;
import java.util.*;
public class MySQLSkijasDataAccess implements SkijasDataAccess {

    private static final String SELECT_SQL = "SELECT * FROM pogled_svi_skijasi";

    private Skijas mapSkijas(ResultSet rs) throws SQLException{
        Nacija n = new Nacija(rs.getInt("idNacija"), rs.getString("kod"), rs.getString("nazivNacije"));
        return new Skijas(rs.getInt("fisCode"), rs.getString("ime"), rs.getString("prezime"),
                rs.getDate("datumRodjenja"), rs.getString("pol"), rs.getBoolean("aktivan"), n);
    }

    @Override
    public List<Skijas> sviSkijasi(){
        List<Skijas> lista = new ArrayList<>();
        Connection conn = null;
        try{
            conn = ConnectionPool.getInstance().getConnection();
            ResultSet rs = conn.prepareStatement(SELECT_SQL + " ORDER BY prezime ASC").executeQuery();
            while(rs.next())
                lista.add(mapSkijas(rs));
        } catch(SQLException e){
            e.printStackTrace();
        } finally {
            ConnectionPool.getInstance().releaseConnection(conn);
        }
        return lista;
    }

    @Override
    public Skijas skijas(int fisCode){
        Connection conn = null;
        try{
            conn = ConnectionPool.getInstance().getConnection();
            PreparedStatement ps = conn.prepareStatement(SELECT_SQL + " WHERE fisCode=?");
            ps.setInt(1, fisCode);
            ResultSet rs = ps.executeQuery();
            if(rs.next())
                return mapSkijas(rs);
        } catch(SQLException e){
            e.printStackTrace();
        } finally {
            ConnectionPool.getInstance().releaseConnection(conn);
        }
        return null;
    }

    @Override
    public List<Skijas> skijasi(String ime, String prezime){
        List<Skijas> lista = new ArrayList<>();
        String sql = SELECT_SQL + " WHERE ime LIKE ? AND prezime LIKE ? ORDER BY prezime ASC";
        Connection conn = null;
        try{
            conn = ConnectionPool.getInstance().getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, "%" + (ime == null ? "" : ime) + "%");
            ps.setString(2, "%" + (prezime == null ? "" : prezime + "%"));
            ResultSet rs = ps.executeQuery();
            if(rs.next())
                lista.add(mapSkijas(rs));
        } catch(SQLException e){
            e.printStackTrace();
        } finally {
            ConnectionPool.getInstance().releaseConnection(conn);
        }
        return lista;
    }

    @Override
    public boolean dodajSkijasa(Skijas s){
        String sql = "INSERT INTO skijas (fisCode, ime, prezime, datumRodjenja, pol, aktivan, NACIJA_idNacija) VALUES(?,?,?,?,?,?,?)";
        Connection conn = null;
        try{
            conn = ConnectionPool.getInstance().getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, s.getFisCode());
            ps.setString(2, s.getIme());
            ps.setString(3, s.getPrezime());
            ps.setDate(4, s.getDatumRodjenja() != null ? new java.sql.Date(s.getDatumRodjenja().getTime()) : null);
            ps.setString(5, s.getPol());
            ps.setBoolean(6, s.isAktivan());
            ps.setInt(7, s.getNacija().getIdNacija());
            return ps.executeUpdate() > 0;
        } catch(SQLException e){
            e.printStackTrace();
            return false;
        } finally {
            ConnectionPool.getInstance().releaseConnection(conn);
        }
    }

    @Override
    public boolean azurirajSkijasa(Skijas s){
        String sql = "UPDATE skijas SET ime=?, prezime=?, datumRodjenja=?, pol=?, aktivan=?, NACIJA_idNacija=? WHERE fisCode=?";
        Connection conn = null;
        try{
            conn = ConnectionPool.getInstance().getConnection();
            PreparedStatement ps  = conn.prepareStatement(sql);
            ps.setString(1, s.getIme());
            ps.setString(2, s.getPrezime());
            ps.setDate(3, s.getDatumRodjenja() != null ? new java.sql.Date(s.getDatumRodjenja().getTime()) : null);
            ps.setString(4, s.getPol());
            ps.setBoolean(5, s.isAktivan());
            ps.setInt(6, s.getNacija().getIdNacija());
            ps.setInt(7, s.getFisCode());
            return ps.executeUpdate() > 0;
        } catch(SQLException e){
            e.printStackTrace();
            return false;
        } finally {
            ConnectionPool.getInstance().releaseConnection(conn);
        }
    }

    @Override
    public boolean obrisiSkijasa(Skijas s){
        String sql = "DELETE FROM skijas WHERE fisCode=?";
        Connection conn = null;
        try{
            conn = ConnectionPool.getInstance().getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, s.getFisCode());
            return ps.executeUpdate() > 0;
        } catch(SQLException e){
            e.printStackTrace();
            return false;
        } finally {
            ConnectionPool.getInstance().releaseConnection(conn);
        }
    }
}
