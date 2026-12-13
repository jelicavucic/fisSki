package org.etf.bp.fis.data.mysql;

import org.etf.bp.fis.data.SezonaDataAccess;
import org.etf.bp.fis.entity.Sezona;
import java.sql.*;
import java.util.*;

public class MySQLSezonaDataAccess implements SezonaDataAccess{

    @Override
    public List<Sezona> sveSezone(){
        List<Sezona> lista = new ArrayList<>();
        String sql = "SELECT idSezona, naziv, godina, datumPocetka, datumZavrsetka FROM sezona ORDER BY naziv DESC";
        Connection conn = null;
        try{
            conn = ConnectionPool.getInstance().getConnection();
            ResultSet rs = conn.prepareStatement(sql).executeQuery();
            while(rs.next())
                lista.add(new Sezona(
                        rs.getInt("idSezona"),
                        rs.getString("naziv"),
                        rs.getInt("godina"),
                        rs.getDate("datumPocetka"),
                        rs.getDate("datumZavrsetka")
                ));
        } catch(SQLException e){
            e.printStackTrace();
        } finally {
            ConnectionPool.getInstance().releaseConnection(conn);
        }
        return lista;
    }

    @Override
    public boolean dodajSezonu(Sezona s){
        String sql = "INSERT INTO sezona (naziv, godina, datumPocetka, datumZavrsetka) VALUES (?, ?, ?, ?)";
        Connection conn = null;
        try{
            conn = ConnectionPool.getInstance().getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, s.getNaziv());
            ps.setInt(2, s.getGodina());
            ps.setDate(3, s.getDatumPocetka() != null ? new java.sql.Date(s.getDatumPocetka().getTime()) : null);
            ps.setDate(4, s.getDatumZavrsetka() != null ? new java.sql.Date(s.getDatumZavrsetka().getTime()) : null);
            return ps.executeUpdate() > 0;
        } catch(SQLException e){
            e.printStackTrace();
            return false;
        } finally {
            ConnectionPool.getInstance().releaseConnection(conn);
        }
    }

    @Override
    public boolean azurirajSezonu(Sezona s){
        String sql = "UPDATE sezona SET naziv=?, godina=?, datumPocetka=?, datumZavrsetka=? WHERE idSezona=?";
        Connection conn = null;
        try{
            conn = ConnectionPool.getInstance().getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, s.getNaziv());
            ps.setInt(2, s.getGodina());
            ps.setDate(3, s.getDatumPocetka() != null ? new java.sql.Date(s.getDatumPocetka().getTime()) : null);
            ps.setDate(4, s.getDatumZavrsetka() != null ? new java.sql.Date(s.getDatumZavrsetka().getTime()) : null);
            ps.setInt(5, s.getIdSezona());
            return ps.executeUpdate() > 0;
        } catch(SQLException e){
            e.printStackTrace();
            return false;
        } finally {
            ConnectionPool.getInstance().releaseConnection(conn);
        }
    }

    @Override
    public boolean obrisiSezonu(Sezona s){
        String sql = "DELETE FROM sezona WHERE idSezona=?";
        Connection conn = null;
        try{
            conn = ConnectionPool.getInstance().getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, s.getIdSezona());
            return ps.executeUpdate() > 0;
        } catch (SQLException e){
            e.printStackTrace();
            return false;
        } finally {
            ConnectionPool.getInstance().releaseConnection(conn);
        }
    }
}