package es.studium.practica2;

/**
 * Programa principal: prueba todos los métodos de ClientePersistenciaJNRB.
 */
public class TestHotelJNRB
{
	public static void main(String[] args)
	{
		ClienteJNRB[] clientes =
		{
				new ClienteJNRB("Javier Nicolás", "Rodríguez Barrios", "javier@example.com", "11111111H", "clave1"),
				new ClienteJNRB("María", "López García", "maria@example.com", "22222222J", "clave2"),
				new ClienteJNRB("Carlos", "Pérez Ruiz", "carlos@example.com", "33333333P", "clave3")
		};

		System.out.println("--- CREAR CLIENTES ---");
		for (ClienteJNRB c : clientes)
		{
			int id = ClientePersistenciaJNRB.crearCliente(c.getNombre(), c.getApellidos(), c.getEmail(), c.getDni(),
					c.getClave());
			if (id == -1)
			{
				System.out.println("No se puede continuar. Revise la base de datos.");
				return;
			}
			c.setIdCliente(id);
			System.out.println("Cliente creado con id " + id);
		}

		System.out.println("\n--- LEER CLIENTES ---");
		for (ClienteJNRB c : clientes)
		{
			mostrarCliente(c.getIdCliente());
		}

		System.out.println("\n--- ACTUALIZAR CLIENTE ---");
		int idActualizar = clientes[1].getIdCliente();
		boolean actualizado = ClientePersistenciaJNRB.actualizarCliente(idActualizar, "email",
				"maria.lopez@example.com");
		System.out.println("¿Actualizado el cliente " + idActualizar + "? " + actualizado);
		mostrarCliente(idActualizar);

		System.out.println("\n--- ELIMINAR CLIENTE ---");
		// Creamos un cliente temporal para borrarlo y conservar los tres anteriores
		int idTemporal = ClientePersistenciaJNRB.crearCliente("Cliente", "Temporal", "temporal@example.com",
				"44444444A", "clave4");
		System.out.println("Cliente temporal creado con id " + idTemporal);
		mostrarCliente(idTemporal);
		boolean eliminado = ClientePersistenciaJNRB.eliminarCliente(idTemporal);
		System.out.println("¿Eliminado el cliente " + idTemporal + "? " + eliminado);
		System.out.println("Nombre tras eliminarlo: " + ClientePersistenciaJNRB.leerCliente(idTemporal, "nombre"));
	}

	// Muestra por consola todos los datos de un cliente leídos de la base de datos
	private static void mostrarCliente(int id)
	{
		System.out.println("Id: " + ClientePersistenciaJNRB.leerCliente(id, "idCliente")
				+ " | Nombre: " + ClientePersistenciaJNRB.leerCliente(id, "nombre")
				+ " | Apellidos: " + ClientePersistenciaJNRB.leerCliente(id, "apellidos")
				+ " | Email: " + ClientePersistenciaJNRB.leerCliente(id, "email")
				+ " | DNI: " + ClientePersistenciaJNRB.leerCliente(id, "dni")
				+ " | Clave: " + ClientePersistenciaJNRB.leerCliente(id, "clave"));
	}
}
