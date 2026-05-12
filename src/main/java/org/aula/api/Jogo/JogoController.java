package org.aula.api.Jogo;

import io.swagger.v3.oas.annotations.Operation;
import org.aula.dao.JogoDao;
import org.aula.model.Jogo;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;


import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/jogo")
public class JogoController {

    private final JogoDao jogoDao;

    public JogoController(JogoDao jogoDao) {
        this.jogoDao = jogoDao;
    }

    @GetMapping("/{id}")
    public JogoResponse buscarPorId(@PathVariable long id) {
        Jogo item = jogoDao.findById(id);

        if (item == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Jogo não encontrado");
        }

        return JogoResponse.fromEntity(item);
    }

    @GetMapping("/next-id")
    public long proximoId(){
        return jogoDao.nextId();
    }

    @PostMapping("/update")
    public JogoResponse atualizar(@RequestBody JogoRequest request) {
        if (request.id() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Id e obrigatorio para atualizacao");
        }
        return JogoResponse.fromEntity(jogoDao.update(request.toEntity()));
    }

    @PostMapping("/{id}/delete")
    public ResponseEntity<Void> removerPorId(@PathVariable long id) {
        if (!jogoDao.DeleteById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Jogo nao encontrado");
        }
        return ResponseEntity.noContent().build();
    }
}
