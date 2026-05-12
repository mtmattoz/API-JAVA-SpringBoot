package org.aula.api.Partida;

import io.swagger.v3.oas.annotations.Operation;
import org.aula.dao.PartidaDao;
import org.aula.model.Partida;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/partida")
public class PartidaController {

    private final PartidaDao partidaDao;

    public PartidaController(PartidaDao partidaDao) {
        this.partidaDao = partidaDao;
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
