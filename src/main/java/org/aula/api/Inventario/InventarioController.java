package org.aula.api.Inventario;

import io.swagger.v3.oas.annotations.Operation;
import org.aula.dao.InventarioDao;
import org.aula.model.Inventario;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/inventario")
public class InventarioController {

    private final InventarioDao inventarioDao;

    public InventarioController(InventarioDao inventarioDao) {
        this.inventarioDao = inventarioDao;
    }

    @Operation(summary = "Listar inventários")
    @GetMapping
    public List<InventarioResponse> listarInventario() {
        return inventarioDao.findAll()
                .stream()
                .map(InventarioResponse::fromEntity)
                .toList();
    }
    @Operation(summary = "Buscar inventário por ID")
    @GetMapping("/{id}")
    public InventarioResponse buscarPorId(@PathVariable long id) {
        Inventario inventario = inventarioDao.findById(id);

        if (inventario == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Inventario não encontrado");
        }

        return InventarioResponse.fromEntity(inventario);
    }
    @Operation(summary = "Buscar próximo ID")
    @GetMapping("/next-id")
    public long proximoId(){
        return inventarioDao.nextId();
    }

    @PostMapping("/create")
    @Operation(summary = "Criar Inventario", description = "Cria um novo jogo, se o ID não for informado o sistema usa o próximo ID")
    public ResponseEntity<InventarioResponse> criar(@RequestBody InventarioRequest request){
        Inventario inventario = request.toEntity();
        if (request.id() == null){
            inventario.setId(inventarioDao.nextId());
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(InventarioResponse.fromEntity(inventarioDao.create(inventario)));
    }

    @PostMapping("/update")
    @Operation(
            summary = "Atualizar Inventário",
            description = "Atualiza um inventário existente pelo ID informado"
    )
    public InventarioResponse atualizar(@RequestBody InventarioRequest request) {
        if (request.id() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Id e obrigatorio para atualizacao");
        }
        return InventarioResponse.fromEntity(inventarioDao.update(request.toEntity()));
    }

    @PostMapping("/{id}/delete")
    @Operation(
            summary = "Remover Inventário",
            description = "Remove um inventário pelo ID"
    )
    public ResponseEntity<Void> removerPorId(@PathVariable long id) {
        if (!inventarioDao.DeleteById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Empresa nao encontrada");
        }
        return ResponseEntity.noContent().build();
    }

}