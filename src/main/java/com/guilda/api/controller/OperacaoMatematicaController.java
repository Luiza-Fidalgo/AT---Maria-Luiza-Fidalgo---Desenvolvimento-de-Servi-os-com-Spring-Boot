package com.guilda.api.controller;

import com.guilda.api.dto.request.OperacaoMatematicaRequest;
import com.guilda.api.dto.response.OperacaoMatematicaResponse;
import com.guilda.api.service.math.OperacaoMatematicaService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;

@RestController
@RequestMapping("/operacoes-matematicas")
public class OperacaoMatematicaController {

    private final OperacaoMatematicaService service;

    public OperacaoMatematicaController(OperacaoMatematicaService service) {
        this.service = service;
    }

    @RequestMapping(value = "/soma", method = RequestMethod.GET)
    public OperacaoMatematicaResponse somarGet(@RequestParam BigDecimal valor1, @RequestParam BigDecimal valor2) {
        return service.somar(valor1, valor2);
    }

    @RequestMapping(value = "/soma", method = RequestMethod.POST)
    public OperacaoMatematicaResponse somarPost(@Valid @RequestBody OperacaoMatematicaRequest request) {
        return service.somar(request.valor1(), request.valor2());
    }

    @RequestMapping(value = "/subtracao", method = RequestMethod.GET)
    public OperacaoMatematicaResponse subtrairGet(@RequestParam BigDecimal valor1, @RequestParam BigDecimal valor2) {
        return service.subtrair(valor1, valor2);
    }

    @RequestMapping(value = "/subtracao", method = RequestMethod.POST)
    public OperacaoMatematicaResponse subtrairPost(@Valid @RequestBody OperacaoMatematicaRequest request) {
        return service.subtrair(request.valor1(), request.valor2());
    }

    @RequestMapping(value = "/multiplicacao", method = RequestMethod.GET)
    public OperacaoMatematicaResponse multiplicarGet(@RequestParam BigDecimal valor1, @RequestParam BigDecimal valor2) {
        return service.multiplicar(valor1, valor2);
    }

    @RequestMapping(value = "/multiplicacao", method = RequestMethod.POST)
    public OperacaoMatematicaResponse multiplicarPost(@Valid @RequestBody OperacaoMatematicaRequest request) {
        return service.multiplicar(request.valor1(), request.valor2());
    }

    @RequestMapping(value = "/divisao", method = RequestMethod.GET)
    public OperacaoMatematicaResponse dividirGet(@RequestParam BigDecimal valor1, @RequestParam BigDecimal valor2) {
        return service.dividir(valor1, valor2);
    }

    @RequestMapping(value = "/divisao", method = RequestMethod.POST)
    public OperacaoMatematicaResponse dividirPost(@Valid @RequestBody OperacaoMatematicaRequest request) {
        return service.dividir(request.valor1(), request.valor2());
    }

    @RequestMapping(value = "/potencia", method = RequestMethod.GET)
    public OperacaoMatematicaResponse potenciaGet(@RequestParam BigDecimal valor1, @RequestParam BigDecimal valor2) {
        return service.potencializar(valor1, valor2);
    }

    @RequestMapping(value = "/potencia", method = RequestMethod.POST)
    public OperacaoMatematicaResponse potenciaPost(@Valid @RequestBody OperacaoMatematicaRequest request) {
        return service.potencializar(request.valor1(), request.valor2());
    }
}
