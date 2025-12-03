package com.banco.apibanco.service;

import com.banco.apibanco.dto.DatosRegistroTransaccion;
import com.banco.apibanco.dto.DatosTransaccion;
import com.banco.apibanco.entity.Cuenta;
import com.banco.apibanco.entity.Transaccion;
import com.banco.apibanco.entity.TipoTransaccion;
import com.banco.apibanco.repository.CuentaRepository;
import com.banco.apibanco.repository.TransaccionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransaccionService {

    private static final Transaccion RETIRO = null;

    private static final Transaccion DEPOSITO = null;

    public static final Transaccion TRANSFERENCIA = null;

    @Autowired
    private TransaccionRepository repository;

    @Autowired
    private CuentaRepository cuentaRepository;

    public DatosTransaccion registrar(DatosRegistroTransaccion datos) {
        Cuenta origen = cuentaRepository.getReferenceById(datos.cuentaOrigenId());
        Cuenta destino = datos.cuentaDestinoId() != null ? cuentaRepository.getReferenceById(datos.cuentaDestinoId()) : null;

        if (datos.monto() <= 0) throw new RuntimeException("Monto debe ser positivo");

        switch (datos.tipo()) {
            case RETIRO -> {
                if (origen.getSaldo() < datos.monto()) throw new RuntimeException("Saldo insuficiente");
                origen.setSaldo(origen.getSaldo() - datos.monto());
            }
            case DEPOSITO -> origen.setSaldo(origen.getSaldo() + datos.monto());
            case TRANSFERENCIA -> {
                if (destino == null) throw new RuntimeException("Cuenta destino requerida para transferencia");
                if (origen.getSaldo() < datos.monto()) throw new RuntimeException("Saldo insuficiente");
                origen.setSaldo(origen.getSaldo() - datos.monto());
                destino.setSaldo(destino.getSaldo() + datos.monto());
            }
            default -> throw new RuntimeException("Tipo de transacción no soportado");
        }

        Transaccion transaccion = new Transaccion();
        transaccion.setCuentaOrigen(origen);
        transaccion.setCuentaDestino(destino);
        transaccion.setMonto(datos.monto());
        transaccion.setTipo(datos.tipo());
        transaccion.setDescripcion(datos.descripcion());
        repository.save(transaccion);

        return new DatosTransaccion(transaccion.getId(), transaccion.getCuentaOrigen().getId(), transaccion.getCuentaDestino() != null ? transaccion.getCuentaDestino().getId() : null,
                transaccion.getMonto(), transaccion.getFecha(), transaccion.getTipo(), transaccion.getDescripcion());
    }

    public List<DatosTransaccion> listarPorCuenta(Long cuentaId) {
        return repository.findByCuentaOrigenId(cuentaId).stream()
                .map(t -> new DatosTransaccion(t.getId(), t.getCuentaOrigen().getId(), t.getCuentaDestino() != null ? t.getCuentaDestino().getId() : null,
                        t.getMonto(), t.getFecha(), t.getTipo(), t.getDescripcion()))
                .toList();
    }

    public void eliminar(Long id) {
        Transaccion transaccion = repository.getReferenceById(id);
        // Rollback simple: invertir la transacción
        switch (transaccion.getTipo()) {
            case RETIRO -> transaccion.getCuentaOrigen().setSaldo(transaccion.getCuentaOrigen().getSaldo() + transaccion.getMonto());
            case DEPOSITO -> transaccion.getCuentaOrigen().setSaldo(transaccion.getCuentaOrigen().getSaldo() - transaccion.getMonto());
            case TRANSFERENCIA -> {
                transaccion.getCuentaOrigen().setSaldo(transaccion.getCuentaOrigen().getSaldo() + transaccion.getMonto());
                if (transaccion.getCuentaDestino() != null) {
                    transaccion.getCuentaDestino().setSaldo(transaccion.getCuentaDestino().getSaldo() - transaccion.getMonto());
                }
            }
        }
        repository.deleteById(id);
    }
}