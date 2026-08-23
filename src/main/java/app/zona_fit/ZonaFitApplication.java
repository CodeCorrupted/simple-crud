package app.zona_fit;

import app.zona_fit.modelo.Cliente;
import app.zona_fit.servicio.IClienteServicio;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;
import java.util.Scanner;

//@SpringBootApplication
public class ZonaFitApplication implements CommandLineRunner {

	@Autowired // inyectamos el servicio
	private IClienteServicio clienteServicio;

	// Este objeto es para imprimir en consola los logs de spring
	private static final Logger log = LoggerFactory.getLogger(ZonaFitApplication.class);

	String nl = System.lineSeparator(); // salto de linea para cualquier plataforma

	public static void main(String[] args) {
		log.info("Iniciando ZonaFitApplication");
		// Levantar la fabrica de Spring
		SpringApplication.run(ZonaFitApplication.class, args);
		log.info("Terminando ZonaFitApplication");
	}

	@Override
	public void run(String... args) throws Exception {
		zonaFitApp();
	}

	private void zonaFitApp() {
		var salir = false;
		var consola = new Scanner(System.in);
		while (!salir) {
			var opcion = mostrarMenu(consola);
			salir = ejecutarOpciones(opcion, consola);
			log.info(nl);
		}
	}

	private int mostrarMenu(Scanner consola) {
		log.info("""
				\n*** Aplicacion Zona Fit (GYM) ***
				1. Listar Clientes
				2. Buscar Cliente
				3. Agregar Cliente
				4. Modificar Cliente
				5. Eliminar Cliente
				6. Salir
				Elige una opcion:\s
				""");
		return Integer.parseInt(consola.nextLine());
	}

	private boolean ejecutarOpciones(int opcion, Scanner consola) {
		var salir = false;
		switch (opcion) {
			case 1 -> {
				log.info(nl + "--- Listado de Clientes ---" + nl);
				List<Cliente> clientes = clienteServicio.listarClientes();
				clientes.forEach(c -> log.info(c.toString() + nl));
			}
			case 2 -> {
				log.info(nl + "--- Buscar Cliente por Id ---" + nl);
				log.info("Id del cliente: ");
				var idCliente = Integer.parseInt(consola.nextLine());
				Cliente cliente = clienteServicio.buscarClientePorId(idCliente);
				if (cliente != null) {
					log.info("Cliente encontrado: " + cliente + nl);
				} else {
					log.info("Cliente no encontrado: " + idCliente + nl);
				}
			}
			case 3 -> {
				log.info(nl + "--- Agregar Cliente ---" + nl);
				log.info("Nombre: ");
				var nombre = consola.nextLine();
				log.info("Apellido: ");
				var apellido = consola.nextLine();
				log.info("Membresia: ");
				var membresia = Integer.parseInt(consola.nextLine());
				var cliente = new Cliente();
				cliente.setNombre(nombre);
				cliente.setApellido(apellido);
				cliente.setMembresia(membresia);
				clienteServicio.guardarCliente(cliente);
				log.info("Cliente agregado: " + cliente + nl);
			}
			case 4 -> {
				log.info(nl + "--- Modificar Cliente ---" + nl);
				log.info("Id Cliente: ");
				var idCliente = Integer.parseInt(consola.nextLine());
				Cliente cliente = clienteServicio.buscarClientePorId(idCliente);
				if (cliente != null) {
					log.info("Nombre: ");
					var nombre = consola.nextLine();
					log.info("Apellido: ");
					var apellido = consola.nextLine();
					log.info("Membresia: ");
					var membresia = Integer.parseInt(consola.nextLine());
					cliente.setNombre(nombre);
					cliente.setApellido(apellido);
					cliente.setMembresia(membresia);
					clienteServicio.guardarCliente(cliente);
					log.info("Cliente modificado: " + cliente + nl);
				} else {
					log.info("Cliente no encontrado: " + idCliente + nl);
				}
			}
			case 5 -> {
				log.info("--- Eliminar cliente ---" + nl);
				log.info("Id Cliente: ");
				var idCliente = Integer.parseInt(consola.nextLine());
				var cliente = clienteServicio.buscarClientePorId(idCliente);
				if (cliente != null) {
					clienteServicio.eliminarCliente(cliente);
					log.info("Cliente eliminado: " + cliente + nl);
				} else {
					log.info("Cliente no encontrado: " + idCliente + nl);
				}
			}
			case 6 -> {
				log.info("Hasta pronto!" + nl + nl);
				salir = true;
			}
			default -> log.info("Opcion no reconocida: " + opcion + nl);
		}
		return salir;
	}
}
