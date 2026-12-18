package io.github.aureon.aureonclientes.Controller;

import io.github.aureon.aureonclientes.model.Clientes;
import io.github.aureon.aureonclientes.service.ClienteService;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("cliente")
@AllArgsConstructor
public class ClienteController {

    private final ClienteService clienteService;

    @GetMapping("{codigo}")
    public ResponseEntity<Clientes> obterPorCodigo(@PathVariable("codigo") Long codigo){
        return clienteService.obterPorCodigo(codigo)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping()
    public ResponseEntity<Clientes> salvarCliente(@RequestBody Clientes cliente){
        return ResponseEntity.ok(clienteService.salvar(cliente));
    }
}
