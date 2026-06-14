package br.com.streaming.spotfydashopee.streaming.interfaces;

import br.com.streaming.spotfydashopee.streaming.application.CriarContaService;
import br.com.streaming.spotfydashopee.streaming.domain.conta.Conta;
import br.com.streaming.spotfydashopee.streaming.interfaces.dto.CriarContaRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/contas")
public class ContaController {

    private final CriarContaService criarContaService;

    public ContaController(CriarContaService criarContaService) {
        this.criarContaService = criarContaService;
    }

    @PostMapping
    public ResponseEntity<Conta> criar(@RequestBody CriarContaRequest request) {
        Conta conta = criarContaService.criar(request);
        return ResponseEntity.ok(conta);
    }
}