package epn.esfot.controller;

import epn.esfot.dao.BaseDAO;
import epn.esfot.model.Producto;
import epn.esfot.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class HolaController {

    @Autowired
    private ProductoRepository productoRepository;

    @GetMapping("/hola")
    public String hola() {
        return "Hola desde Spring Boot!";
    }

    @GetMapping("/productos")
    public List<Producto> obtenerProductos() {
        List<Producto> productos = productoRepository.findAll();
        
        if (productos.isEmpty()) {
            Producto p1 = new Producto();
            p1.setName("Laptop"); p1.setPrecio(2500);
            Producto p2 = new Producto();
            p2.setName("Mouse"); p2.setPrecio(25);
            Producto p3 = new Producto();
            p3.setName("Teclado"); p3.setPrecio(45);
            productoRepository.save(p1);
            productoRepository.save(p2);
            productoRepository.save(p3);
            productos = productoRepository.findAll();
        }
        return productos;
    }

    @GetMapping("/producto")
    public Producto obtenerProductoPorId(@RequestParam int id) {
        Producto p = BaseDAO.buscarPorId(id);
        return p;
    }

    @PostMapping("/producto")
    public Producto crearProducto(@RequestBody Producto producto) {
        return productoRepository.save(producto);
    }

    @PutMapping("/producto")
    public Producto actualizarProducto(@RequestParam int id, @RequestBody Producto productoDetalles) {
        Producto producto = productoRepository.findById(id).orElse(null);
        if (producto != null) {
            producto.setName(productoDetalles.getName());
            producto.setPrecio(productoDetalles.getPrecio());
            return productoRepository.save(producto);
        }
        return null;
    }

    @DeleteMapping("/producto")
    public String eliminarProducto(@RequestParam int id) {
        if (productoRepository.existsById(id)) {
            productoRepository.deleteById(id);
            return "Producto con ID " + id + " eliminado con éxito.";
        }
        return "Producto con ID " + id + " no encontrado.";
    }
}
