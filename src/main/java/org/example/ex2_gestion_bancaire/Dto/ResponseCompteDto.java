package org.example.ex2_gestion_bancaire.Dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ResponseCompteDto {
    private Long id;
    private String nom;
    private String tel;
    private Double solde;
}
