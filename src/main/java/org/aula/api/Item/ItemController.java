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
    public List<ItemResponse> listarItem() {
        return itemDao.findAll()
                .stream()
                .map(ItemResponse::fromEntity)
                .toList();
    }

    @GetMapping("/{id}")
    public ItemResponse buscarPorId(@PathVariable long id) {
        Item item = itemDao.findById(id);

        if (item == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Item não encontrado");
        }

        return ItemResponse.fromEntity(item);
    }

    @GetMapping("/next-id")
    public long proximoId(){
        return itemDao.nextId();
    }

    @PostMapping("/create")
    @Operation(summary = "Criar Jogo", description = "Cria um novo jogo, se o ID não for informado o sistema usa o próximo ID")
    public ResponseEntity<ItemResponse> criar(@RequestBody ItemRequest request){
        Item item = request.toEntity();
        if (request.id() == null){
            item.setId(itemDao.nextId());
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(ItemResponse.fromEntity(itemDao.create(item)));
    }

    @PostMapping("/update")
    public ItemResponse atualizar(@RequestBody ItemRequest request) {
        if (request.id() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Id e obrigatorio para atualizacao");
        }
        return ItemResponse.fromEntity(itemDao.update(request.toEntity()));
    }

    @PostMapping("/{id}/delete")
    public ResponseEntity<Void> removerPorId(@PathVariable long id) {
        if (!itemDao.DeleteById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Empresa nao encontrada");
        }
        return ResponseEntity.noContent().build();
    }

}