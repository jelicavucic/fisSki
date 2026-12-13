package org.etf.bp.fis.data.mysql;

import org.etf.bp.fis.data.NacijaDataAccess;
import org.etf.bp.fis.entity.Nacija;
import java.sql.*;
import java.util.*;
public class MySQLNacijaDataAccess implements NacijaDataAccess {

    @Override
    public List<Nacija> sveNacije(){
        List<Nacija> lista = new ArrayList<>();
        String sql = "SELECT idNacija, kod, naziv FROM nacija ORDER BY naziv ASC";
        Connection conn = null;
        try{
            conn = ConnectionPool.getInstance().getConnection();
            ResultSet rs = conn.prepareStatement(sql).executeQuery();
            while(rs.next())
                lista.add(new Nacija(rs.getInt("idNacija"), rs.getString("kod"), rs.getString("naziv")));
        } catch(SQLException e){
            e.printStackTrace();
        } finally {
            ConnectionPool.getInstance().releaseConnection(conn);
        }
        return lista;
    }

    @Override
    public boolean dodajNaciju(Nacija n){
        String sql = "INSERT INTO nacija (kod, naziv) VALUES (?, ?)";
        Connection conn = null;
        try{
            conn = ConnectionPool.getInstance().getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, n.getKod());
            ps.setString(2, n.getNaziv());
            return ps.executeUpdate() > 0;
        } catch(SQLException e){
            e.printStackTrace();
            return false;
        } finally {
            ConnectionPool.getInstance().releaseConnection(conn);
        }
    }

    @Override
    public boolean azurirajNaciju(Nacija n){
        String sql = "UPDATE nacija SET kod=?, naziv=? WHERE idNacija=?";
        Connection conn = null;
        try{
            conn = ConnectionPool.getInstance().getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, n.getKod());
            ps.setString(2, n.getNaziv());
            ps.setInt(3, n.getIdNacija());
            return ps.executeUpdate() > 0;
        } catch (SQLException e){
            e.printStackTrace();
            return false;
        } finally {
            ConnectionPool.getInstance().releaseConnection(conn);
        }
    }

    @Override
    public boolean obrisiNaciju(Nacija n){
        String sql = "DELETE FROM nacija WHERE idNacija=?";
        Connection conn = null;
        try{
            conn = ConnectionPool.getInstance().getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, n.getIdNacija());
            return ps.executeUpdate() > 0;
        } catch(SQLException e){
            e.printStackTrace();
            return false;
        } finally {
            ConnectionPool.getInstance().releaseConnection(conn);
        }
    }
}
