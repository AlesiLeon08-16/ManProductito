package com.example.demo.service;

import com.example.demo.entity.Kardex;
import com.example.demo.repository.KardexRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class KardexService {

    @Autowired
    private KardexRepository repo;

    public List<Kardex> listar() { return repo.findAll(); }

    public Kardex registrar(Kardex k) {
        List<Kardex> movs = repo.findByCodiProdOrderByCodiKardAsc(k.getCodiProd());
        int saldoAnterior = movs.isEmpty() ? 0 : movs.get(movs.size() - 1).getSaldProd();

        // ← CAMBIO: IllegalArgumentException en vez de RuntimeException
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