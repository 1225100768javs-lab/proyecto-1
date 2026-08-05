package mx.utng.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import mx.utng.database.Conexion;
import mx.utng.model.Usuario;

public class UsuarioDAO {

    // 1. VALIDAR LOGIN
    public boolean validar(String usuario, String password) {
        String sql = "SELECT * FROM tb_usuarios WHERE nombre=? AND password=?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, usuario);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }

        } catch (SQLException e) {
            System.out.println("Error al validar usuario: " + e.getMessage());
        }
        return false;
    }

    // 2. BUSCAR POR ID (Corregido para que devuelva un Usuario)
    public Usuario buscar(int id) {
        String sql = "SELECT * FROM tb_usuarios WHERE ID_Usuario=?";
        Usuario usuario = null;

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    usuario = new Usuario();
                    usuario.setId(rs.getInt("ID_Usuario")); // Asegúrate de que coincida con tu base de datos
                    usuario.setNombre(rs.getString("nombre"));
                    usuario.setApellidos(rs.getString("apellidos"));
                    usuario.setDireccion(rs.getString("direccion"));
                    usuario.setTelefono(rs.getString("telefono"));
                    usuario.setCorreo(rs.getString("correo"));
                    usuario.setPasword(rs.getString("password"));
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al buscar usuario: " + e.getMessage());
        }
        return usuario;
    }
        // LISTAR TODOS LOS LIBROS
    public List<Usuario> listar() {

        List<Usuario> lista = new ArrayList<>();

        String sql = "SELECT * FROM tb_usuario";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {


            while (rs.next()) {

                Usuario usuario = new Usuario();

                usuario.setId(rs.getInt("ID_Usuario")); // Asegúrate de que coincida con tu base de datos
                usuario.setNombre(rs.getString("nombre"));
                usuario.setApellidos(rs.getString("apellidos"));
                usuario.setDireccion(rs.getString("direccion"));
                usuario.setTelefono(rs.getString("telefono"));
                usuario.setCorreo(rs.getString("correo"));
                usuario.setPasword(rs.getString("password"));

                lista.add(usuario);
            }


        } catch (SQLException e) {
            System.out.println("Error al listar libros: " + e.getMessage());
        }

        return lista;
    }

    // 3. GUARDAR / INSERTAR
    public boolean guardar(Usuario usuario) {
        String sql = "INSERT INTO tb_usuarios(nombre, apellidos, direccion, telefono, correo, password) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, usuario.getNombre());
            ps.setString(2, usuario.getApellidos());
            ps.setString(3, usuario.getDireccion());
            ps.setString(4, usuario.getTelefono());
            ps.setString(5, usuario.getCorreo());
            ps.setString(6, usuario.getPasword()); // Corregido typo: getPasword -> getPassword

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al guardar usuario: " + e.getMessage());
        }
        return false;
    }

    // 4. ELIMINAR (Corregido para eliminar de tb_usuarios)
    public boolean eliminar(int id) {
        String sql = "DELETE FROM tb_usuarios WHERE ID_Usuario=?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al eliminar usuario: " + e.getMessage());
            return false;
        }
    }

    // 5. ACTUALIZAR (Corregido para actualizar datos de Usuario)
    public boolean actualizar(Usuario usuario) {
        String sql = "UPDATE tb_usuarios SET nombre=?, apellidos=?, direccion=?, telefono=?, correo=?, password=? WHERE ID_Usuario=?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, usuario.getNombre());
            ps.setString(2, usuario.getApellidos());
            ps.setString(3, usuario.getDireccion());
            ps.setString(4, usuario.getTelefono());
            ps.setString(5, usuario.getCorreo());
            ps.setString(6, usuario.getPasword());
            ps.setInt(7, usuario.getId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al actualizar usuario: " + e.getMessage());
            return false;
        }
    }
}