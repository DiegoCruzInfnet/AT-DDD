package br.com.streaming.spotfydashopee.streaming.interfaces;

import br.com.streaming.spotfydashopee.streaming.application.AssinaturaService;
import br.com.streaming.spotfydashopee.streaming.domain.conta.Conta;
import br.com.streaming.spotfydashopee.streaming.interfaces.dto.AlterarPlanoRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/contas/{contaId}/assinatura")
public class AssinaturaController {

    private final AssinaturaService assinaturaService;

    public AssinaturaController(AssinaturaService assinaturaService) {
        this.assinaturaService = assinaturaService;
    }

    @PutMapping
    public ResponseEntity<Conta> alterarPlano(@PathVariable Long contaId, @RequestBody AlterarPlanoRequest request) {
        Conta conta = assinaturaService.alterarPlano(contaId, request.novoPlano());
        return ResponseEntity.ok(conta);
    }
}