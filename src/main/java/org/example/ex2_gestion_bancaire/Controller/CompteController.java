package org.example.ex2_gestion_bancaire.Controller;

import org.example.ex2_gestion_bancaire.Dto.RequestCompteDto;
import org.example.ex2_gestion_bancaire.Dto.ResponseCompteDto;
import org.example.ex2_gestion_bancaire.Service.CompteServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/comptes")
public class CompteController {
    private CompteServiceImpl compteService;

    @Autowired
    public CompteController(CompteServiceImpl compteService) {
        this.compteService = compteService;
    }
    @PostMapping
    public ResponseEntity<ResponseCompteDto> add(@RequestBody RequestCompteDto requestCompteDto){
        ResponseCompteDto responseCompteDTo = compteService.AddCompte(requestCompteDto);
        return ResponseEntity.ok(responseCompteDTo);
    }

    @GetMapping
    public ResponseEntity<List<ResponseCompteDto>> getall(){
        List<ResponseCompteDto> compteDTos = compteService.GetAllcomptes();
        return ResponseEntity.ok(compteDTos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResponseCompteDto> get(@PathVariable Long id){
        ResponseCompteDto responseCompteDTo = compteService.GetCompteById(id);
        return ResponseEntity.ok(responseCompteDTo);

    }

    @PutMapping("/{id}")
    public ResponseEntity<ResponseCompteDto> update(@PathVariable Long id,@RequestBody RequestCompteDto requestCompteDto){
        ResponseCompteDto responseCompteDTo = compteService.UpdateCompte(id, requestCompteDto);
        return ResponseEntity.ok(responseCompteDTo);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity delete(@PathVariable Long id){
        compteService.DeleteCompte(id);
        return ResponseEntity.ok().build();
    }

    @PatchMapping("/crediter/{id}/{m}")
    ResponseEntity<ResponseCompteDto> crediter(@PathVariable Long id, @PathVariable Double m){
        ResponseCompteDto responseCompteDTo = compteService.creditCompte(id, m);
        return ResponseEntity.ok(responseCompteDTo);
    }

    @PatchMapping("/debiter/{id}/{m}")
    ResponseEntity<ResponseCompteDto> debiter(@PathVariable Long id, @PathVariable Double m){
        ResponseCompteDto responseCompteDTo = compteService.debitCompte(id, m);
        return ResponseEntity.ok(responseCompteDTo);
    }

}
