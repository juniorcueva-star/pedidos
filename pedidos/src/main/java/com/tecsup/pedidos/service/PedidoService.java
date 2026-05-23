package com.tecsup.pedidos.service;

import com.tecsup.pedidos.dto.DetallePedidoRequest;
import com.tecsup.pedidos.dto.PedidoRequest;
import com.tecsup.pedidos.entity.Cliente;
import com.tecsup.pedidos.entity.DetallePedido;
import com.tecsup.pedidos.entity.Pedido;
import com.tecsup.pedidos.entity.Producto;
import com.tecsup.pedidos.exception.RecursoNoEncontradoException;
import com.tecsup.pedidos.exception.StockInsuficienteException;
import com.tecsup.pedidos.repository.ClienteRepository;
import com.tecsup.pedidos.repository.PedidoRepository;
import com.tecsup.pedidos.repository.ProductoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final ClienteRepository clienteRepository;
    private final ProductoRepository productoRepository;

    public List<Pedido> listar() {
        return pedidoRepository.findAll();
    }

    public Pedido buscarPorId(Long id) {
        return pedidoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Pedido no encontrado"));
    }

    public Pedido registrar(PedidoRequest request) {
        Cliente cliente = clienteRepository.findById(request.getClienteId())
                .orElseThrow(() -> new RecursoNoEncontradoException("Cliente no encontrado"));

        Pedido pedido = new Pedido();
        pedido.setFecha(LocalDate.now());
        pedido.setCliente(cliente);

        List<DetallePedido> detalles = new ArrayList<>();
        double total = 0.0;

        for (DetallePedidoRequest detalleRequest : request.getDetalles()) {
            Producto producto = productoRepository.findById(detalleRequest.getProductoId())
                    .orElseThrow(() -> new RecursoNoEncontradoException("Producto no encontrado"));

            Integer cantidad = detalleRequest.getCantidad();

            if (producto.getStock() < cantidad) {
                throw new StockInsuficienteException(
                        "Stock insuficiente para el producto: " + producto.getNombre()
                );
            }

            double subtotal = cantidad * producto.getPrecio();

            DetallePedido detalle = new DetallePedido();
            detalle.setProducto(producto);
            detalle.setCantidad(cantidad);
            detalle.setSubtotal(subtotal);
            detalle.setPedido(pedido);

            detalles.add(detalle);
            total += subtotal;

            producto.setStock(producto.getStock() - cantidad);
            productoRepository.save(producto);
        }

        pedido.setTotal(total);
        pedido.setDetalles(detalles);

        return pedidoRepository.save(pedido);
    }

    public void eliminar(Long id) {
        Pedido pedido = buscarPorId(id);
        pedidoRepository.delete(pedido);
    }
}