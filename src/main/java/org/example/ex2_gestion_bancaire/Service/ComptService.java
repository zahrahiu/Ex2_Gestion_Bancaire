package org.example.ex2_gestion_bancaire.Service;

import org.example.ex2_gestion_bancaire.Dto.RequestCompteDto;
import org.example.ex2_gestion_bancaire.Dto.ResponseCompteDto;

import java.util.List;

public interface ComptService {
    public ResponseCompteDto AddCompte(RequestCompteDto requestCompteDto);
    public List<ResponseCompteDto> GetAllcomptes();
    public ResponseCompteDto GetCompteById(Long id);
    public ResponseCompteDto UpdateCompte(Long id,RequestCompteDto requestCompteDto);
    public void DeleteCompte(Long id);
    public ResponseCompteDto creditCompte(Long id,Double m);
    public ResponseCompteDto debitCompte(Long id,Double m);
}
