package app.zona_fit.servicio;

import app.zona_fit.modelo.Cliente;

import java.util.List;

public interface IClienteServicio {
    public List<Cliente> listarClientes();
    public Cliente buscarClientePorId(Integer id);
    // Este metodo se encarga de actualizar y agregar un cliente
    public void guardarCliente(Cliente cliente);
    public void eliminarCliente(Cliente cliente);
}
