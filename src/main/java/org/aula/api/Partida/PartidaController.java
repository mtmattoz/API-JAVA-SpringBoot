package org.aula.api.Partida;

import io.swagger.v3.oas.annotations.Operation;
import org.aula.api.Inventario.InventarioResponse;
import org.aula.dao.PartidaDao;
import org.aula.model.Partida;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/partida")
public class PartidaController {

    private final PartidaDao partidaDao;

    public PartidaController(PartidaDao partidaDao) {
        this.partidaDao = partidaDao;
    }

    @GetMapping
    public List<PartidaResponse> listarPartidas() {
        return partidaDao.findAll()
                .stream()
                .map(PartidaResponse::fromEntity)
                .toList();
    }

    @GetMapping("/{id}")
    public PartidaResponse buscarPorId(@PathVariable long id) {
        Partida partida = partidaDao.findById(id);

        if (partida == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Partida não encontrada");
        }

        return PartidaResponse.fromEntity(partida);
    }

    @GetMapping("/next-id")
    public long proximoId(){
        return partidaDao.nextId();
    }

    @PostMapping("/create")
    @Operation(summary = "Criar Partida", description = "Cria uma novo partida, se o ID não for informado o sistema usa o próximo ID")
    public ResponseEntity<PartidaResponse> criar(@RequestBody PartidaRequest request){
        Partida partida = request.toEntity();
        if (request.id() == null){
            partida.setId(partidaDao.nextId());
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(PartidaResponse.fromEntity(partidaDao.create(partida)));
    }

    @PostMapping("/update")
    public PartidaResponse atualizar(@RequestBody PartidaRequest request) {
        if (request.id() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Id e obrigatorio para atualizacao");
        }
        return PartidaResponse.fromEntity(partidaDao.update(request.toEntity()));
    }

    @PostMapping("/{id}/delete")
    public ResponseEntity<Void> removerPorId(@PathVariable long id) {
        if (!partidaDao.DeleteById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Partida nao encontrado");
        }
        return ResponseEntity.noContent().build();
    }
}
