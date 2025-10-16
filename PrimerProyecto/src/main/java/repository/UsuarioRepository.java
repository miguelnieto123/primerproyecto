package repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import db.Conexion;
import model.Usuario;

public class UsuarioRepository {
    /** Insertar usuario a la base de datos */
    public void insertarUsuario(Usuario usuario) {
        /* Sentencia SQL */
        String sql = "INSERT INTO usuario (nombre, edad) VALUES (?, ?)";

        /*
         * Intetamos traer nuestra cadena de conexion e intentamos insertar nombre y
         * edad al usuario
         */
        try (Connection conn = Conexion.getConnection()) {
            /* Preparar nuestra cadena de conexion con nuestra sentencia SQL */
            PreparedStatement preparedStatement = conn.prepareStatement(sql);

            /*
             * Preparamos nuestra sentencia SQL con los parametros que debemos insertar
             * (nombre, edad)
             */
            preparedStatement.setString(1, usuario.getNombre());
            preparedStatement.setLong(2, usuario.getEdad());

            /* Ejecutamos nuestra sentencia SQL preparada */
            preparedStatement.execute();

            /* Mensaje informativo para el usuario de inserción exitosa */
            System.out.println("Usuario insertado correctamente");

            /* Atrapamos un posible error, si es que lo hay */
        } catch (Exception e) {
            /* Imprimir en consola el error */
            e.printStackTrace();
        }
    }

    /**
     * Obtiene todos los usuarios registrados en la base de datos.
     * 
     * @return lista de objetos Usuario
     */
    public List<Usuario> listarUsuarios() {
        List<Usuario> usuarios = new ArrayList<>();
        String sql = "SELECT * FROM usuario";

        try (Connection connection = Conexion.getConnection()) {
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(sql);

            // Recorremos el resultado y lo convertimos a objetos Usuario
            while (resultSet.next()) {
                usuarios.add(new Usuario(
                        resultSet.getInt("id"),
                        resultSet.getString("nombre"),
                        resultSet.getLong("edad")));

            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return usuarios;
    }

    public static void listarUsuarioEspecifico(int id) {
    String sql = "SELECT * FROM usuario WHERE id = ?";

    try (Connection connection = Conexion.getConnection();
         PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

        preparedStatement.setInt(1, id);

        ResultSet resultSet = preparedStatement.executeQuery();

        if (resultSet.next()) {
            int Id = resultSet.getInt("id");
            String nombre = resultSet.getString("nombre");
            long edad = resultSet.getLong("edad");

            System.out.println("Usuario :");
            System.out.println("ID: " + Id);
            System.out.println("Nombre: " + nombre);
            System.out.println("Edad: " + edad);
        } else {
            System.out.println("Usuario no encontardo");
        }

    } catch (Exception e) {
        e.printStackTrace();

    }
}

public static void EliminarUsuarios(int id) {
    String sql = "DELETE FROM usuario WHERE id = ?";

    try (Connection connection = Conexion.getConnection();
         PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

        preparedStatement.setInt(1, id);

        
        ResultSet resultSet = preparedStatement.executeQuery();
        if (resultSet.next()) {
            int Id = resultSet.getInt("id");
            String nombre = resultSet.getString("nombre");
            long edad = resultSet.getLong("edad");

            System.out.println("Usuario :");
            System.out.println("ID: " + Id);
            System.out.println("Nombre: " + nombre);
            System.out.println("Edad: " + edad);
        } else {
            System.out.println("Usuario no encontardo");
        }


    } catch (Exception e) {
        e.printStackTrace();
    }
}

public static void actualizarUsuario(Usuario usuario) {
    String sql = "UPDATE usuario SET nombre = ?, edad = ? WHERE id = ?";

    try (Connection connection = Conexion.getConnection();
         PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

        preparedStatement.setString(1, usuario.getNombre());
        preparedStatement.setLong(2, usuario.getEdad());
        preparedStatement.setInt(3, usuario.getId());

        int filasActualizadas = preparedStatement.executeUpdate();

        if (filasActualizadas > 0) {
            System.out.println("Usuario actualizado correctamente.");
        } else {
            System.out.println("No se encontró ningún usuario con ese ID.");
        }

    } catch (SQLException e) {
        System.out.println("Error al actualizar usuario: " + e.getMessage());
    }
}



}                                                                                              