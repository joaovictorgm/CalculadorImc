package com.example.Controller;

import com.example.dtos.ImcResponseDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/imc")
@CrossOrigin

public class ImcController {
    @GetMapping("/calcular")
    public ResponseEntity<ImcResponseDTO>calcular(@RequestParam double peso, @RequestParam double altura){

        ImcResponseDTO resultado = new ImcResponseDTO();

        ImcResponseDTO classificacao = new ImcResponseDTO();

        resultado.setImc(peso / (altura * altura));
        if(resultado.getImc() <= 18.5 ){
            classificacao.setClassificacao("Abaixo do peso");

        } else if (resultado.getImc() > 18.5 || resultado.getImc() <= 24.9 ){
            resultado.setClassificacao("Peso normal");
        } else if (resultado.getImc() >= 25.0|| resultado.getImc() < 29.9) {
            resultado.setClassificacao("Sobrepeso");
        } else if (resultado.getImc() >= 30.0 || resultado.getImc() < 30.0){
            resultado.setClassificacao("Obesidade Grau I");
        } else if (resultado.getImc() >= 35.0 || resultado.getImc() <39.9){
            resultado.setClassificacao("Obesidade Grau II");
        } else if ( resultado.getImc ()>= 40.0)
            resultado.setClassificacao("Obesidade Grau III");

        return ResponseEntity.ok(resultado);

    }
}
