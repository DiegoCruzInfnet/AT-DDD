package br.com.streaming.spotfydashopee.transacao.interfaces;

import br.com.streaming.spotfydashopee.transacao.application.AutorizarTransacaoService;
import br.com.streaming.spotfydashopee.transacao.domain.transacao.StatusTransacao;
import br.com.streaming.spotfydashopee.transacao.domain.transacao.Transacao;
import br.com.streaming.spotfydashopee.transacao.interfaces.dto.AutorizarTransacaoRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/transacoes")
public class TransacaoController {

    private final AutorizarTransacaoService autorizarTransacaoService;

    public TransacaoController(AutorizarTransacaoService autorizarTransacaoService) {
        this.autorizarTransacaoService = autorizarTransacaoService;
    }

    @PostMapping("/autorizar")
    public ResponseEntity<Transacao> autorizar(@RequestBody AutorizarTransacaoRequest request) {
        Transacao novaTransacao = new Transacao(
                null,
                StatusTransacao.RECUSADA, // valor inicial neutro, definido pelo Service
                request.valor(),
                LocalDateTime.now(),
                request.comerciante(),
                request.contaId()
        );

        Transacao resultado = autorizarTransacaoService.autorizar(novaTransacao);
        return ResponseEntity.ok(resultado);
    }
}