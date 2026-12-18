package io.github.aureon.aureonclientes.service;

import io.github.aureon.aureonclientes.model.Clientes;
import io.github.aureon.aureonclientes.repository.ClienteRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@AllArgsConstructor
public class ClienteService {
    private final ClienteRepository clienteRepository;

    public Clientes salvar(Clientes cliente){
        return clienteRepository.save(cliente);
    }

    public Optional<Clientes> obterPorCodigo(Long codigo){
        return clienteRepository.findById(codigo);
    }
}
