package com.example.demo.service;

import com.example.demo.entity.Kardex;
import com.example.demo.entity.Producto;
import com.example.demo.repository.KardexRepository;
import com.example.demo.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class KardexService {

    @Autowired
    private KardexRepository repo;

    @Autowired
    private ProductoRepository productoRepo;

    public List<Kardex> listar() { return repo.findAll(); }

    public Kardex registrar(Kardex k) {
        Integer codiProd = k.getProducto() != null ? k.getProducto().getCodiProd() : null;
        if (codiProd == null) throw new IllegalArgumentException("codiProd es requerido");

        Producto producto = productoRepo.findById(codiProd)
                .orElseThrow(() -> new IllegalArgumentException("Producto no encontrado: " + codiProd));
        k.setProducto(producto);

        List<Kardex> movs = repo.findByProductoCodiProdOrderByFechaMoviAsc(codiProd);
        int saldoAnterior = movs.isEmpty() ? 0 : movs.get(movs.size() - 1).getSaldProd();

        if (k.getTipoOper() == 0 && k.getCantProd() > saldoAnterior) {
            throw new IllegalArgumentException("Stock insuficiente. Saldo actual: " + saldoAnterior);
        }

        int nuevoSaldo = k.getTipoOper() == 1
                ? saldoAnterior + k.getCantProd()
                : saldoAnterior - k.getCantProd();

        k.setSaldProd(nuevoSaldo);
        return repo.save(k);
    }

    public List<Kardex> ultimosSaldos() {
        return repo.findUltimoSaldoPorProducto();
    }
}