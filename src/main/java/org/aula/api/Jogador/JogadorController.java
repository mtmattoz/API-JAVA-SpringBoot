package org.aula.api.Jogador;

import io.swagger.v3.oas.annotations.Operation;
import org.aula.dao.JogadorDao;
import org.aula.model.Jogador;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/jogador")
public class JogadorController {

    private final JogadorDao jogadorDao;

    public JogadorController(JogadorDao jogadorDao) {
        this.jogadorDao = jogadorDao;
    }

    @GetMapping("/{id}")
    public JogadorResponse buscarPorId(@PathVariable long id) {
        Jogador item = jogadorDao.findById(id);

        if (item == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Jogador não encontrado");
        }

        return JogadorResponse.fromEntity(item);
    }

    @GetMapping("/next-id")
    public long proximoId(){
        return jogadorDao.nextId();
    }

    @PostMapping("/update")
    public JogadorResponse atualizar(@RequestBody JogadorRequest request) {
        if (request.id() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Id e obrigatorio para atualizacao");
        }
        return JogadorResponse.fromEntity(jogadorDao.update(request.toEntity()));
    }

    @PostMapping("/{id}/delete")
    public ResponseEntity<Void> removerPorId(@PathVariable long id) {
        if (!jogadorDao.DeleteById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Jogador nao encontrado");
        }
        return ResponseEntity.noContent().build();
    }


}