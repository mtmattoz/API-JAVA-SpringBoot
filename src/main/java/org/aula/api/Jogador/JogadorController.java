package org.aula.api.Jogador;

import io.swagger.v3.oas.annotations.Operation;
import org.aula.api.Inventario.InventarioResponse;
import org.aula.dao.JogadorDao;
import org.aula.model.Jogador;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/jogador")
public class JogadorController {

    private final JogadorDao jogadorDao;

    public JogadorController(JogadorDao jogadorDao) {
        this.jogadorDao = jogadorDao;
    }

    @GetMapping
    @Operation(summary = "Listar Jogadores", description = "Retorna todos os jogadores cadastrados")
    public List<JogadorResponse> listarJogadores() {
        return jogadorDao.findAll()
                .stream()
                .map(JogadorResponse::fromEntity)
                .toList();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar Jogador por ID", description = "Retorna um jogador pelo ID informado")
    public JogadorResponse buscarPorId(@PathVariable long id) {
        Jogador item = jogadorDao.findById(id);

        if (item == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Jogador não encontrado");
        }

        return JogadorResponse.fromEntity(item);
    }

    @GetMapping("/next-id")
    @Operation(summary = "Próximo ID", description = "Retorna o próximo ID disponível para jogador")
    public long proximoId(){
        return jogadorDao.nextId();
    }

    @PostMapping("/create")
    @Operation(summary = "Criar Jogador", description = "Cria um novo jogador, se o ID não for informado o sistema usa o próximo ID")
    public ResponseEntity<JogadorResponse> criar(@RequestBody JogadorRequest request){
        Jogador jogador = request.toEntity();
        if (request.id() == null){
            jogador.setId(jogadorDao.nextId());
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(JogadorResponse.fromEntity(jogadorDao.create(jogador)));
    }

    @PostMapping("/update")
    @Operation(summary = "Atualizar Jogador", description = "Atualiza os dados de um jogador existente")
    public JogadorResponse atualizar(@RequestBody JogadorRequest request) {
        if (request.id() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Id e obrigatorio para atualizacao");
        }
        return JogadorResponse.fromEntity(jogadorDao.update(request.toEntity()));
    }

    @PostMapping("/{id}/delete")
    @Operation(summary = "Remover Jogador", description = "Remove um jogador pelo ID informado")
    public ResponseEntity<Void> removerPorId(@PathVariable long id) {
        if (!jogadorDao.DeleteById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Jogador nao encontrado");
        }
        return ResponseEntity.noContent().build();
    }

}