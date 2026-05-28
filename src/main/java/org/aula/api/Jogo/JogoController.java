package org.aula.api.Jogo;

import io.swagger.v3.oas.annotations.Operation;
import org.aula.api.Inventario.InventarioResponse;
import org.aula.dao.JogoDao;
import org.aula.model.Jogo;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;


import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/jogo")
public class JogoController {

    private final JogoDao jogoDao;

    public JogoController(JogoDao jogoDao) {
        this.jogoDao = jogoDao;
    }

    @GetMapping
    @Operation(summary = "Listar Jogos", description = "Retorna todos os jogos cadastrados")
    public List<JogoResponse> listarJogos() {
        return jogoDao.findAll()
                .stream()
                .map(JogoResponse::fromEntity)
                .toList();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar Jogo por ID", description = "Retorna um jogo pelo ID informado")
    public JogoResponse buscarPorId(@PathVariable long id) {
        Jogo item = jogoDao.findById(id);

        if (item == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Jogo não encontrado");
        }

        return JogoResponse.fromEntity(item);
    }

    @GetMapping("/next-id")
    @Operation(summary = "Próximo ID", description = "Retorna o próximo ID disponível para jogo")
    public long proximoId(){
        return jogoDao.nextId();
    }

    @PostMapping("/create")
    @Operation(summary = "Criar Jogo", description = "Cria um novo jogo, se o ID não for informado o sistema usa o próximo ID")
    public ResponseEntity<JogoResponse> criar(@RequestBody JogoRequest request){
        Jogo jogo = request.toEntity();
        if (request.id() == null){
            jogo.setId(jogoDao.nextId());
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(JogoResponse.fromEntity(jogoDao.create(jogo)));
    }

    @PostMapping("/update")
    @Operation(summary = "Atualizar Jogo", description = "Atualiza os dados de um jogo existente")
    public JogoResponse atualizar(@RequestBody JogoRequest request) {
        if (request.id() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Id e obrigatorio para atualizacao");
        }
        return JogoResponse.fromEntity(jogoDao.update(request.toEntity()));
    }

    @PostMapping("/{id}/delete")
    @Operation(summary = "Remover Jogo", description = "Remove um jogo pelo ID informado")
    public ResponseEntity<Void> removerPorId(@PathVariable long id) {
        if (!jogoDao.DeleteById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Jogo nao encontrado");
        }
        return ResponseEntity.noContent().build();
    }
}