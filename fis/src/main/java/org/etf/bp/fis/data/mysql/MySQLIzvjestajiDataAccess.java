package org.etf.bp.fis.data.mysql;

import org.etf.bp.fis.data.IzvjestajiDataAccess;
import org.etf.bp.fis.entity.PoredakStavka;
import org.etf.bp.fis.entity.NacijaPoredakStavka;

import java.sql.*;
import java.util.*;

public class MySQLIzvjestajiDataAccess implements IzvjestajiDataAccess {

    @Override
    public List<PoredakStavka> poredakPoSezoni(int idSezona, String pol){
        List<PoredakStavka> lista = new ArrayList<>();
        Connection conn = null;
        try{
            conn = ConnectionPool.getInstance().getConnection();
            CallableStatement cs = conn.prepareCall("{CALL poredak_po_sezoni(?, ?)}");
            cs.setInt(1,idSezona);
            cs.setString(2, pol);
            ResultSet rs = cs.executeQuery();
            while(rs.next())
                lista.add(new PoredakStavka(
                        rs.getInt("redni_broj"),
                        rs.getString("ime"),
                        rs.getString("prezime"),
                        rs.getString("nacija"),
                        rs.getInt("ukupno_bodova"),
                        rs.getInt("broj_trka")
                ));
        }catch(SQLException e){
            e.printStackTrace();
        } finally {
            ConnectionPool.getInstance().releaseConnection(conn);
        }
        return lista;
    }

    @Override
    public List<PoredakStavka> poredakPoDisciplini(int idDisciplina, int idSezona, String pol){
        List<PoredakStavka> lista = new ArrayList<>();
        Connection conn = null;
        try{
            conn = ConnectionPool.getInstance().getConnection();
            CallableStatement cs = conn.prepareCall("{CALL poredak_po_disciplini(?, ?, ?)}");
            cs.setInt(1, idDisciplina);
            cs.setInt(2, idSezona);
            cs.setString(3, pol);
            ResultSet rs = cs.executeQuery();
            while(rs.next()){
                lista.add(new PoredakStavka(
                        rs.getInt("redni_broj"),
                        rs.getString("ime"),
                        rs.getString("prezime"),
                        rs.getString("nacija"),
                        rs.getInt("ukupno_bodova"),
                        0
                ));
            }
        } catch(SQLException e){
            e.printStackTrace();
        }finally {
            ConnectionPool.getInstance().releaseConnection(conn);
        }
        return lista;
    }

    @Override
    public List<NacijaPoredakStavka> poredakNacijaPoSezoni(int idSezona){
        List<NacijaPoredakStavka> lista = new ArrayList<>();
        Connection conn = null;
        try{
            conn = ConnectionPool.getInstance().getConnection();
            CallableStatement cs = conn.prepareCall("{CALL poredak_nacija_po_sezoni(?)}");
            cs.setInt(1, idSezona);
            ResultSet rs = cs.executeQuery();
            while(rs.next())
                lista.add(new NacijaPoredakStavka(
                        rs.getInt("redni_broj"),
                        rs.getString("kod"),
                        rs.getString("nacija"),
                        rs.getInt("ukupno_bodova"),
                        rs.getInt("broj_skijasa")
                ));
        } catch(SQLException e){
            e.printStackTrace();
        } finally{
            ConnectionPool.getInstance().releaseConnection(conn);
        }
        return lista;
    }
}
