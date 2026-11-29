package es.studium.practica2;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

/**
 * Operaciones CRUD sobre la tabla clienteJNRB de la base de datos hotelJNRB.
 */
public class ClientePersistenciaJNRB
{
	// Datos de conexión (usuario por defecto de XAMPP)
	private static final String URL = "jdbc:mysql://localhost:3306/hotelJNRB";
	private static final String USUARIO = "root";
	private static final String CLAVE = "";

	// Columnas permitidas: el nombre de una columna no se puede pasar con "?",
	// así que se comprueba contra esta lista para evitar inyección SQL
	private static final List<String> CAMPOS = List.of("nombre", "apellidos", "email", "dni", "clave");

	private static Connection conectar() throws SQLException
	{
		return DriverManager.getConnection(URL, USUARIO, CLAVE);
	}

	/* Devuelve el id del nuevo cliente, o -1 si no se ha podido crear */
	public static int crearCliente(String nombre, String apellidos, String email, String dni, String clave)
	{
		String sql = "INSERT INTO clienteJNRB (nombre, apellidos, email, dni, clave) VALUES (?, ?, ?, ?, ?)";
		// try con recursos: cierra la conexión y la sentencia automáticamente
		try (Connection conexion = conectar();
				PreparedStatement sentencia = conexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS))
		{
			sentencia.setString(1, nombre);
			sentencia.setString(2, apellidos);
			sentencia.setString(3, email);
			sentencia.setString(4, dni);
			sentencia.setString(5, clave);
			sentencia.executeUpdate();
			// Recuperamos el id generado por AUTO_INCREMENT
			try (ResultSet claves = sentencia.getGeneratedKeys())
			{
				if (claves.next())
				{
					return claves.getInt(1);
				}
			}
		}
		catch (SQLException e)
		{
			System.out.println("Error al crear el cliente: " + e.getMessage());
		}
		return -1;
	}

	/* Devuelve el valor de la columna "campo" del cliente, o null si no existe */
	public static String leerCliente(int idCliente, String campo)
	{
		if (!campo.equals("idCliente") && !CAMPOS.contains(campo))
		{
			System.out.println("El campo '" + campo + "' no existe");
			return null;
		}
		String sql = "SELECT " + campo + " FROM clienteJNRB WHERE idCliente = ?";
		try (Connection conexion = conectar(); PreparedStatement sentencia = conexion.prepareStatement(sql))
		{
			sentencia.setInt(1, idCliente);
			try (ResultSet resultado = sentencia.executeQuery())
			{
				if (resultado.next())
				{
					return resultado.getString(1);
				}
			}
		}
		catch (SQLException e)
		{
			System.out.println("Error al leer el cliente: " + e.getMessage());
		}
		return null;
	}

	/* Actualiza la columna "campo" del cliente. Devuelve true si se ha actualizado */
	public static boolean actualizarCliente(int idCliente, String campo, String nuevoValor)
	{
		// El idCliente es la clave primaria y no se permite modificarlo
		if (!CAMPOS.contains(campo))
		{
			System.out.println("El campo '" + campo + "' no se puede actualizar");
			return false;
		}
		String sql = "UPDATE clienteJNRB SET " + campo + " = ? WHERE idCliente = ?";
		try (Connection conexion = conectar(); PreparedStatement sentencia = conexion.prepareStatement(sql))
		{
			sentencia.setString(1, nuevoValor);
			sentencia.setInt(2, idCliente);
			return sentencia.executeUpdate() == 1;
		}
		catch (SQLException e)
		{
			System.out.println("Error al actualizar el cliente: " + e.getMessage());
		}
		return false;
	}

	/* Elimina el cliente. Devuelve true si se ha eliminado */
	public static boolean eliminarCliente(int idCliente)
	{
		String sql = "DELETE FROM clienteJNRB WHERE idCliente = ?";
		try (Connection conexion = conectar(); PreparedStatement sentencia = conexion.prepareStatement(sql))
		{
			sentencia.setInt(1, idCliente);
			return sentencia.executeUpdate() == 1;
		}
		catch (SQLException e)
		{
			System.out.println("Error al eliminar el cliente: " + e.getMessage());
		}
		return false;
	}
}
