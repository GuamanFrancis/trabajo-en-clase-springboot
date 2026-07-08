package epn.esfot.dao;

import epn.esfot.model.Producto;
import epn.esfot.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class BaseDAO {

    private static ProductoRepository productoRepository;

    @Autowired
    public BaseDAO(ProductoRepository repo) {
        BaseDAO.productoRepository = repo;
    }

    public static Producto buscarPorId(int id) {
        if (productoRepository == null) {
            return null;
        }
        return productoRepository.findById(id).orElse(null);
    }
}
