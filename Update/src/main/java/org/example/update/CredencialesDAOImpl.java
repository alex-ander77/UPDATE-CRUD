package org.example.update;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class CredencialesDAOImpl implements CredencialesDAO {

    @Override
    public boolean guardar(Credenciales credenciales) {
        String sql = "INSERT INTO credenciales(nombre, apellido, cedula) VALUES (?, ?, ?)";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, credenciales.getNombre());
            ps.setString(2, credenciales.getApellido());
            ps.setInt(3, credenciales.getCedula());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }


    @Override
    public boolean actualizar(Credenciales credenciales){
        String sql = "UPDATE credenciales set nombre=?, apellido=?, cedula=? WHERE id=?";
        try(Connection con = Conexion.getConexion();
            PreparedStatement ps = con.prepareStatement(sql)){
            ps.setString(1, credenciales.getNombre());
            ps.setString(2, credenciales.getApellido());
            ps.setInt(3, credenciales.getCedula());
            ps.setInt(4, credenciales.getId());

            return ps.executeUpdate() > 0;
        } catch (SQLException e){
            e.printStackTrace();
        }
        return false;
    }
}
