package dao;

import conexion.Conexion;
import model.Evento;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class EventoDAO {

    // 🔹 INSERTAR
    public void insertar(Evento evento) {

        String sql = "INSERT INTO evento_circo (departamento, municipio, tipo_silleteria, valor, fecha_inicio, fecha_fin) VALUES (?, ?, ?, ?, ?, ?)";

        try {
            Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, evento.getDepartamento());
            ps.setString(2, evento.getMunicipio());
            ps.setString(3, evento.getTipoSilleteria());
            ps.setDouble(4, evento.getValor());
            ps.setString(5, evento.getFechaInicio());
            ps.setString(6, evento.getFechaFin());

            ps.executeUpdate();

            System.out.println("Evento registrado correctamente ✔");

        } catch (SQLException e) {
            System.out.println("Error al insertar ❌");
            System.out.println(e.getMessage());
        }
    }

    // 🔹 LISTAR (SELECT)
    public void listar() {

        String sql = "SELECT * FROM evento_circo";

        try {
            Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Departamento: " + rs.getString("departamento"));
                System.out.println("Municipio: " + rs.getString("municipio"));
                System.out.println("Tipo Silletería: " + rs.getString("tipo_silleteria"));
                System.out.println("Valor: " + rs.getDouble("valor"));
                System.out.println("Fecha Inicio: " + rs.getString("fecha_inicio"));
                System.out.println("Fecha Fin: " + rs.getString("fecha_fin"));
                System.out.println("Estado: " + rs.getString("estado"));
                System.out.println("----------------------");
            }

        } catch (SQLException e) {
            System.out.println("Error al consultar ❌");
            System.out.println(e.getMessage());
        }
    }

    // 🔹 ACTUALIZAR (UPDATE)
    public void actualizar(Evento evento) {

        String sql = "UPDATE evento_circo SET departamento=?, municipio=?, tipo_silleteria=?, valor=?, fecha_inicio=?, fecha_fin=? WHERE id=?";

        try {
            Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, evento.getDepartamento());
            ps.setString(2, evento.getMunicipio());
            ps.setString(3, evento.getTipoSilleteria());
            ps.setDouble(4, evento.getValor());
            ps.setString(5, evento.getFechaInicio());
            ps.setString(6, evento.getFechaFin());
            ps.setInt(7, evento.getId());

            ps.executeUpdate();

            System.out.println("Evento actualizado correctamente ✔");

        } catch (SQLException e) {
            System.out.println("Error al actualizar ❌");
            System.out.println(e.getMessage());
        }
    }
    public void cambiarEstado(int id, String estado) {
        
        String sql = "UPDATE evento_circo SET estado=? WHERE id=?";
  
         try {
           Connection con = Conexion.conectar(); 
           PreparedStatement ps = con.prepareStatement(sql);
           
           ps.setString(1, estado);
           ps.setInt(2, id);
           
           ps.executeUpdate();
           
           System.out.println("Estado actualizado ✔");
        }
         
         catch (SQLException e) {
             System.out.println("Error al cambiar estado ❌");
             System.out.println(e.getMessage());
        }  
    }          
}