package it.prova.motociclettajdbc.dao;

import it.prova.motociclettajdbc.connection.MyConnection;
import it.prova.motociclettajdbc.model.Motocicletta;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class MotociclettaDAO {

    // SELECT BY ID
    public Motocicletta findById(Long id) {
        if (id == null || id <= 0) throw new RuntimeException("Id inserito non valido.");
        Connection c = null;
        PreparedStatement ps = null;    // necessario per "comporre" la query sql
        ResultSet rs = null;            // necessario per salvare in un dato da poter utilizzare il risultato della query
        Motocicletta moto = null;

        try {
            c = MyConnection.getConnection();
            ps = c.prepareStatement("select * from motocicletta m where m.id=?;");      //prepareStatement() appartiene all'interfaccia Connection e si occupa di inviare la query a sql
            ps.setLong(1, id);

            rs = ps.executeQuery();

            if (rs.next()) {
                moto = new Motocicletta();
                moto.setId(rs.getLong("id"));
                moto.setMarca(rs.getString("marca"));
                moto.setModello(rs.getString("modello"));
                moto.setCilindrata(rs.getInt("cilindrata"));
                moto.setDataImmatricolazione(rs.getDate("dataimmatricolazione"));
            }

        } catch (Exception e) {

            e.printStackTrace();

        } finally {
            try {
                rs.close();     // Il ResultSet tiene in memoria i dati letti dal database: non chiudendolo si mantiene la memoria occupata.
                ps.close();     // Il PreparedStatement tiene la query compilata nel database: non chiudendolo, si accumulano statement e si intasa il db
                c.close();      // Connessione fisica al db, consuma risorse.

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return moto;
    }


    // SELECT ALL
    public List<Motocicletta> selectAll() {

        Connection c = null;
        ResultSet rs = null;
        Statement s = null;         // basta "statement" quando la query non deve essere "composta"
        Motocicletta moto = null;
        List<Motocicletta> result = new ArrayList<>();

        try {

            c = MyConnection.getConnection();
            s = c.createStatement();

            rs = s.executeQuery("select * from motocicletta;");

            while (rs.next()) {
                moto = new Motocicletta();
                moto.setId(rs.getLong("id"));
                moto.setMarca(rs.getString("marca"));
                moto.setModello(rs.getString("modello"));
                moto.setCilindrata(rs.getInt("cilindrata"));
                moto.setDataImmatricolazione(rs.getDate("dataimmatricolazione"));
                result.add(moto);
            }

        } catch (Exception e) {

            e.printStackTrace();

        } finally {
            try {
                rs.close();
                s.close();
                c.close();

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return result;
    }

    // UPDATE
    public int update(Motocicletta moto) {
        if (moto == null || !(moto instanceof Motocicletta)) throw new RuntimeException("Oggetto inserito non valido.");

        Connection c = null;
        PreparedStatement ps = null;
        int result = 0;

        try {
            c = MyConnection.getConnection();
            ps = c.prepareStatement("UPDATE motocicletta SET marca=?, modello=?, cilindrata=?, dataimmatricolazione=? where id=?;");
            ps.setString(1, moto.getMarca());
            ps.setString(2, moto.getModello());
            ps.setInt(3, moto.getCilindrata());
            ps.setDate(4, new java.sql.Date(moto.getDataImmatricolazione().getTime()));
            ps.setLong(5, moto.getId());

            result = ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();

        } finally {
            try {
                ps.close();
                c.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return result;
    }

    // DELETE BY ID
    public int delete(Long idDaEliminare) {
        if (idDaEliminare == null || idDaEliminare < 1) throw new RuntimeException("Id inserito non valido.");

        Connection c = null;
        PreparedStatement ps = null;
        int result = 0;

        try {

            c = MyConnection.getConnection();
            ps = c.prepareStatement("DELETE from motocicletta where id=?;");
            ps.setLong(1, idDaEliminare);

            result = ps.executeUpdate();

        } catch (Exception e) {

            e.printStackTrace();

        } finally {
            try {
                ps.close();
                c.close();

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return result;
    }

    // INSERT

    public int insert(Motocicletta moto) {
        if (moto == null || !(moto instanceof Motocicletta)) throw new RuntimeException("Oggetto inserito non valido.");

        Connection c = null;
        PreparedStatement ps = null;
        int result = 0;

        try {

            c = MyConnection.getConnection();
            ps = c.prepareStatement(
                    "INSERT INTO motocicletta (marca, modello, cilindrata, dataimmatricolazione) VALUES (?, ?, ?, ?) ");
            ps.setString(1, moto.getMarca());
            ps.setString(2, moto.getModello());
            ps.setInt(3, moto.getCilindrata());
            ps.setDate(4, new java.sql.Date(moto.getDataImmatricolazione().getTime()));

            result = ps.executeUpdate();

        } catch (Exception e) {

            e.printStackTrace();

        } finally {
            try {
                ps.close();
                c.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return result;
    }


    /*
    PreparedStatement -> per inviare una query parametrizzata al database
    Statement -> per inviare una query statica (senza parametri)
    ResultSet -> per contenere il risultato di una SELECT
    */
}