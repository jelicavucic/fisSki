package org.etf.bp.fis.data.mysql;

import org.etf.bp.fis.entity.Disciplina;
import org.etf.bp.fis.data.DisciplinaDataAccess;
import java.sql.*;
import java.util.*;
public class MySQLDisciplinaDataAccess implements DisciplinaDataAccess{

    @Override
    public List<Disciplina> sveDiscipline(){
        List<Disciplina> lista = new ArrayList<>();
        String sql = "SELECT idDisciplina, naziv, oznaka FROM disciplina ORDER BY naziv ASC";
        Connection conn = null;
        try{
            conn = ConnectionPool.getInstance().getConnection();
            ResultSet rs = conn.prepareStatement(sql).executeQuery();
            while(rs.next())
                lista.add(new Disciplina(rs.getInt("idDisciplina"), rs.getString("naziv"), rs.getString("oznaka")));
        } catch(SQLException e){
            e.printStackTrace();
        } finally {
            ConnectionPool.getInstance().releaseConnection(conn);
        }
        return lista;
    }

    @Override
    public boolean dodajDisciplinu(Disciplina d){
        String sql = "INSERT INTO disciplina (naziv, oznaka) VALUES (?, ?)";
        Connection conn = null;
        try{
            conn = ConnectionPool.getInstance().getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, d.getNaziv());
            ps.setString(2, d.getOznaka());
            return ps.executeUpdate() > 0;
        } catch(SQLException e){
            e.printStackTrace();
            return false;
        } finally{
            ConnectionPool.getInstance().releaseConnection(conn);
        }
    }

    @Override
    public boolean azurirajDisciplinu(Disciplina d){
        String sql = "UPDATE disciplina SET naziv=?, oznaka=? WHERE idDisciplina=?";
        Connection conn = null;
        try{
            conn = ConnectionPool.getInstance().getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, d.getNaziv());
            ps.setString(2, d.getOznaka());
            ps.setInt(3, d.getIdDisciplina());
            return ps.executeUpdate() > 0;
        } catch(SQLException e){
            e.printStackTrace();
            return false;
        } finally {
            ConnectionPool.getInstance().releaseConnection(conn);
        }
    }

    @Override
    public boolean obrisiDisciplinu(Disciplina d){
        String sql = "DELETE FROM disciplina WHERE idDisciplina=?";
        Connection conn = null;
        try{
            conn = ConnectionPool.getInstance().getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, d.getIdDisciplina());
            return ps.executeUpdate() > 0;
        } catch(SQLException e){
            e.printStackTrace();
            return false;
        } finally {
            ConnectionPool.getInstance().releaseConnection(conn);
        }
    }
}
