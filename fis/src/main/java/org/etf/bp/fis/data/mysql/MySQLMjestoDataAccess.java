package org.etf.bp.fis.data.mysql;

import org.etf.bp.fis.entity.Mjesto;
import org.etf.bp.fis.data.MjestoDataAccess;
import java.sql.*;
import java.util.*;

public class MySQLMjestoDataAccess implements MjestoDataAccess {

    @Override
    public List<Mjesto> svaMjesta(){
        List<Mjesto> lista = new ArrayList<>();
        String sql = "SELECT idMjesto, naziv, drzava FROM mjesto ORDER BY naziv ASC";
        Connection conn = null;
        try{
            conn = ConnectionPool.getInstance().getConnection();
            ResultSet rs = conn.prepareStatement(sql).executeQuery();
            while(rs.next())
                lista.add(new Mjesto(rs.getInt("idMjesto"), rs.getString("naziv"), rs.getString("drzava")));
        } catch(SQLException e){
            e.printStackTrace();
        } finally{
            ConnectionPool.getInstance().releaseConnection(conn);
        }
        return lista;
    }

    @Override
    public boolean dodajMjesto(Mjesto m){
        String sql = "INSERT INTO mjesto (naziv, drzava) VALUES (?, ?)";
        Connection conn = null;
        try{
            conn = ConnectionPool.getInstance().getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, m.getNaziv());
            ps.setString(2, m.getDrzava());
            return ps.executeUpdate() > 0;
        } catch(SQLException e){
            e.printStackTrace();
            return false;
        } finally {
            ConnectionPool.getInstance().releaseConnection(conn);
        }
    }

    @Override
    public boolean obrisiMjesto(Mjesto m){
        String sql = "DELETE FROM mjesto WHERE idMjesto=?";
        Connection conn = null;
        try{
            conn = ConnectionPool.getInstance().getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, m.getIdMjesto());
            return ps.executeUpdate() > 0;
        } catch (SQLException e){
            e.printStackTrace();
            return false;
        } finally{
            ConnectionPool.getInstance().releaseConnection(conn);
        }
    }

    @Override
    public boolean azurirajMjesto(Mjesto m){
        String sql = "UPDATE mjesto SET naziv=?, drzava=? WHERE idMjesto=?";
        Connection conn = null;
        try{
            conn = ConnectionPool.getInstance().getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, m.getNaziv());
            ps.setString(2, m.getDrzava());
            ps.setInt(3, m.getIdMjesto());
            return ps.executeUpdate() > 0;
        } catch(SQLException e){
            e.printStackTrace();
            return false;
        } finally{
            ConnectionPool.getInstance().releaseConnection(conn);
        }
    }
}