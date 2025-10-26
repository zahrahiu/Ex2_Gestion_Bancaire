package org.example.ex2_gestion_bancaire.Controller;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.servers.Server;
import org.example.ex2_gestion_bancaire.Dto.RequestCompteDto;
import org.example.ex2_gestion_bancaire.Dto.ResponseCompteDto;
import org.example.ex2_gestion_bancaire.Service.CompteServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@OpenAPIDefinition(
        info = @Info(
                title= "Gestion des Comptes bancaire",
                description = "opérations de banque",
                version = "1.0.0"
        ),
        servers = @Server(
                url = "http://localhost:8082/"
        )
)

@RestController
@RequestMapping("/v1/comptes")
public class CompteController {
    private CompteServiceImpl compteService;
    public CompteController(CompteServiceImpl compteService) {
        this.compteService = compteService;
    }

    @Operation(
            summary = " Ajouter un compte",
            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    required = true,
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = RequestCompteDto.class )
                    )
            ),
            responses = {
                    @ApiResponse(responseCode = "200", description = "bien enregiter",
                            content = @Content(
                                    mediaType = "application/json",
                                    schema = @Schema(implementation = ResponseCompteDto.class )
                            )
                    ),

                    @ApiResponse(responseCode = "4xx",description = "erreur client"),
                    @ApiResponse(responseCode = "5xx",description = "erreur serveur"),
            }
    )
    @PostMapping
    public ResponseEntity<ResponseCompteDto> add(@RequestBody RequestCompteDto requestCompteDto){
        ResponseCompteDto responseCompteDTo = compteService.AddCompte(requestCompteDto);
        return ResponseEntity.ok(responseCompteDTo);
    }

    @Operation(
            summary = " Afficher liste des compte",

            responses = {
                    @ApiResponse(responseCode = "200", description = "bien enregiter",
                            content = @Content(
                                    mediaType = "application/json",
                                    array = @ArraySchema(schema = @Schema(implementation = ResponseCompteDto.class ))
                            )
                    ),
                    @ApiResponse(responseCode = "4xx",description = "erreur client"),
                    @ApiResponse(responseCode = "5xx",description = "erreur serveur"),
            }
    )

    @GetMapping
    public ResponseEntity<List<ResponseCompteDto>> getall(){
        List<ResponseCompteDto> compteDTos = compteService.GetAllcomptes();
        return ResponseEntity.ok(compteDTos);
    }


    @Operation(
            summary = " Afficher compte par Id",
            parameters = @Parameter(name = "id", required = true),
            responses = {
                    @ApiResponse(responseCode = "200", description = "bien afficher",
                            content = @Content(
                                    mediaType = "application/json",
                                    schema = @Schema(implementation = ResponseCompteDto.class )
                            )
                    ),
                    @ApiResponse(responseCode = "4xx",description = "erreur client"),
                    @ApiResponse(responseCode = "5xx",description = "erreur serveur"),
            }
    )
    @GetMapping("/{id}")
    public ResponseEntity<ResponseCompteDto> get(@PathVariable Long id){
        ResponseCompteDto responseCompteDTo = compteService.GetCompteById(id);
        return ResponseEntity.ok(responseCompteDTo);

    }

    @Operation(
            summary = " Modifier un compte",
            parameters = @Parameter(name = "id", required = true),
            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    required = true,
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = RequestCompteDto.class )
                    )
            ),
            responses = {
                    @ApiResponse(responseCode = "200", description = "bien modifier",
                            content = @Content(
                                    mediaType = "application/json",
                                    schema = @Schema(implementation = ResponseCompteDto.class )
                            )
                    ),

                    @ApiResponse(responseCode = "4xx",description = "erreur client"),
                    @ApiResponse(responseCode = "5xx",description = "erreur serveur"),
            }
    )

    @PutMapping("/{id}")
    public ResponseEntity<ResponseCompteDto> update(@PathVariable Long id,@RequestBody RequestCompteDto requestCompteDto){
        ResponseCompteDto responseCompteDTo = compteService.UpdateCompte(id, requestCompteDto);
        return ResponseEntity.ok(responseCompteDTo);
    }

    @Operation(
            summary = " supprimer compte par Id",
            parameters = @Parameter(name = "id", required = true),
            responses = {
                    @ApiResponse(responseCode = "200", description = "bien supprimer"),
                    @ApiResponse(responseCode = "4xx",description = "erreur client"),
                    @ApiResponse(responseCode = "5xx",description = "erreur serveur"),
            }
    )
    @DeleteMapping("/{id}")
    public ResponseEntity delete(@PathVariable Long id){
        compteService.DeleteCompte(id);
        return ResponseEntity.ok().build();
    }

    @Operation(
            summary = " Créditer un compte",
            parameters = {
                    @Parameter(name = "id",required = true),
                    @Parameter(name = "m", required = true)
            },
            responses = {
                    @ApiResponse(responseCode = "200", description = " Solde bien modifier",
                            content = @Content(
                                    mediaType = "application/json",
                                    schema = @Schema(implementation = ResponseCompteDto.class )
                            )
                    ),
                    @ApiResponse(responseCode = "4xx",description = "erreur client"),
                    @ApiResponse(responseCode = "5xx",description = "erreur serveur"),
            }
    )
    @PatchMapping("/crediter/{id}/{m}")
    ResponseEntity<ResponseCompteDto> crediter(@PathVariable Long id, @PathVariable Double m){
        ResponseCompteDto responseCompteDTo = compteService.creditCompte(id, m);
        return ResponseEntity.ok(responseCompteDTo);
    }

    @Operation(
            summary = " Debiter un compte",
            parameters = {
                    @Parameter(name = "id",required = true),
                    @Parameter(name = "m", required = true)
            },
            responses = {
                    @ApiResponse(responseCode = "200", description = " Solde bien modifier",
                            content = @Content(
                                    mediaType = "application/json",
                                    schema = @Schema(implementation = ResponseCompteDto.class )
                            )
                    ),
                    @ApiResponse(responseCode = "4xx",description = "erreur client"),
                    @ApiResponse(responseCode = "5xx",description = "erreur serveur"),
            }
    )

    @PatchMapping("/debiter/{id}/{m}")
    ResponseEntity<ResponseCompteDto> debiter(@PathVariable Long id, @PathVariable Double m){
        ResponseCompteDto responseCompteDTo = compteService.debitCompte(id, m);
        return ResponseEntity.ok(responseCompteDTo);
    }

}
