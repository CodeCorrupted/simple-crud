package app.zona_fit.controlador;

import app.zona_fit.modelo.Cliente;
import app.zona_fit.servicio.IClienteServicio;
import jakarta.annotation.PostConstruct;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import lombok.Data;
import org.primefaces.PrimeFaces;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Data
@ViewScoped // Debido a que usamos AJAX
public class IndexControlador {
    @Autowired
    IClienteServicio clienteServicio;
    private List<Cliente> clientes;
    private Cliente clienteSelecionado;
    private static final Logger log = LoggerFactory.getLogger(IndexControlador.class);

    /*
    Como esta clase es controlada por JavaServer Faces, no se puede usar el constructor
    por lo que usamos un metodo con el decorador @PostConstruct para terminar de inicializar
    cualquier caracteristica necesaria
     */
    @PostConstruct
    public void init(){
        cargarDatos();
    }

    public void cargarDatos(){
        this.clientes = this.clienteServicio.listarClientes();
        this.clientes.forEach(c -> log.info(c.toString()));
    }

    public void agregarCliente(){
        this.clienteSelecionado = new Cliente();
    }

    public void guardarCliente(){
        log.info("Cliente a guardar: " + this.clienteSelecionado.toString());
        // Agregar
        if(this.clienteSelecionado.getId() == null){
            this.clienteServicio.guardarCliente(this.clienteSelecionado);
            this.clientes.add(this.clienteSelecionado);
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("Cliente Agregado"));
        } else { // Modificar (update)
            this.clienteServicio.guardarCliente(this.clienteSelecionado);
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("Cliente Actualizado"));
        }
        // Ocultar la ventana modal
        PrimeFaces.current().executeScript("PF('ventanaModalCliente').hide()");
        // Actualizar la tabla usando AJAX
        PrimeFaces.current().ajax().update("forma-clientes:mensajes", "forma-clientes:clientes-tabla");
        // Reset del objeto seleccionado
        this.clienteSelecionado = null;
    }

    public void eliminarCliente(){
        log.info("Cliente a eliminar: " + this.clienteSelecionado.toString());
        this.clienteServicio.eliminarCliente(this.clienteSelecionado);
        // Eliminar el registro de la lista de clientes
        this.clientes.remove(this.clienteSelecionado);
        // Reset del objeto de cliente seleccionado
        this.clienteSelecionado = null;
        FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("Cliente Eliminado"));
        PrimeFaces.current().ajax().update("forma-clientes:mensajes", "forma-clientes:clientes-tabla");
    }
}
