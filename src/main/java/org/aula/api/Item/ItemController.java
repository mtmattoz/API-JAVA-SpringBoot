package org.aula.api.Item;

import io.swagger.v3.oas.annotations.Operation;
import org.aula.api.Inventario.InventarioResponse;
import org.aula.dao.ItemDao;
import org.aula.model.Item;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/item")
public class ItemController {

    private final ItemDao itemDao;

    public ItemController(ItemDao itemDao) {
        this.itemDao = itemDao;
    }


    @GetMapping
    @Operation(summary = "Listar Itens", description = "Retorna todos os itens cadastrados")
    public List<ItemResponse> listarItem() {
        return itemDao.findAll()
                .stream()
                .map(ItemResponse::fromEntity)
                .toList();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar Item por ID", description = "Retorna um item pelo ID informado")
    public ItemResponse buscarPorId(@PathVariable long id) {
        Item item = itemDao.findById(id);

        if (item == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Item não encontrado");
        }

        return ItemResponse.fromEntity(item);
    }

    @GetMapping("/next-id")
    @Operation(summary = "Próximo ID", description = "Retorna o próximo ID disponível para item")
    public long proximoId(){
        return itemDao.nextId();
    }

    @PostMapping("/create")
    @Operation(summary = "Criar Item", description = "Cria um novo item, se o ID não for informado o sistema usa o próximo ID")
    public ResponseEntity<ItemResponse> criar(@RequestBody ItemRequest request){
        Item item = request.toEntity();
        if (request.id() == null){
            item.setId(itemDao.nextId());
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(ItemResponse.fromEntity(itemDao.create(item)));
    }

    @PostMapping("/update")
    @Operation(summary = "Atualizar Item", description = "Atualiza os dados de um item existente")
    public ItemResponse atualizar(@RequestBody ItemRequest request) {
        if (request.id() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Id e obrigatorio para atualizacao");
        }
        return ItemResponse.fromEntity(itemDao.update(request.toEntity()));
    }

    @PostMapping("/{id}/delete")
    @Operation(summary = "Remover Item", description = "Remove um item pelo ID informado")
    public ResponseEntity<Void> removerPorId(@PathVariable long id) {
        if (!itemDao.DeleteById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Empresa nao encontrada");
        }
        return ResponseEntity.noContent().build();
    }

}