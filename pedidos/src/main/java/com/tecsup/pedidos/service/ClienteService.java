package com.tecsup.pedidos.service;

import com.tecsup.pedidos.entity.Cliente;
import com.tecsup.pedidos.exception.RecursoNoEncontradoException;
import com.tecsup.pedidos.exception.ReglaNegocioException;
import com.tecsup.pedidos.repository.ClienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClienteService {

    private final ClienteRepository clienteRepository;

    public List<Cliente> listar() {
        return clienteRepository.findAll();
    }

    public Cliente buscarPorId(Long id) {
        return clienteRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Cliente no encontrado"));
    }

    public Cliente guardar(Cliente cliente) {
        if (clienteRepository.existsByCorreo(cliente.getCorreo())) {
            throw new ReglaNegocioException("El correo ya está registrado");
        }
        return clienteRepository.save(cliente);
    }

    public Cliente actualizar(Long id, Cliente cliente) {
        Cliente clienteExistente = buscarPorId(id);

        if (!clienteExistente.getCorreo().equals(cliente.getCorreo())
                && clienteRepository.existsByCorreo(cliente.getCorreo())) {
            throw new ReglaNegocioException("El correo ya está registrado");
        }

        clienteExistente.setNombres(cliente.getNombres());
        clienteExistente.setApellidos(cliente.getApellidos());
        clienteExistente.setCorreo(cliente.getCorreo());
        clienteExistente.setTelefono(cliente.getTelefono());
        clienteExistente.setDireccion(cliente.getDireccion());

        return clienteRepository.save(clienteExistente);
    }

    public void eliminar(Long id) {
        Cliente cliente = buscarPorId(id);
        clienteRepository.delete(cliente);
    }
}