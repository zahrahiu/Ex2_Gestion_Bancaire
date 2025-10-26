package org.example.ex2_gestion_bancaire.Service;
import org.example.ex2_gestion_bancaire.Dto.RequestCompteDto;
import org.example.ex2_gestion_bancaire.Dto.ResponseCompteDto;
import org.example.ex2_gestion_bancaire.Entities.Compte;
import org.example.ex2_gestion_bancaire.Mappers.CompteMapper;
import org.example.ex2_gestion_bancaire.Repository.CompteRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CompteServiceImpl implements ComptService{
    private CompteRepository compteRepository;
    private CompteMapper compteMapper;

    public CompteServiceImpl(CompteRepository compteRepository, CompteMapper compteMapper) {
        this.compteRepository = compteRepository;
        this.compteMapper = compteMapper;

    }


    @Override
    public ResponseCompteDto AddCompte(RequestCompteDto requestCompteDto) {
        Compte compte = compteMapper.DTO_TO_ENTITY(requestCompteDto);
        Compte savedCompte = compteRepository.save(compte);
        return compteMapper.ENTITY_TO_DTO(savedCompte);
    }

    @Override
    public List<ResponseCompteDto> GetAllcomptes() {
        List<Compte> comptes = compteRepository.findAll();
        List<ResponseCompteDto> responseCompteDtos = new ArrayList<>();
        for (Compte compte : comptes) {
            responseCompteDtos.add(compteMapper.ENTITY_TO_DTO(compte));
        }
        return responseCompteDtos;
    }

    @Override
    public ResponseCompteDto GetCompteById(Long id) {
        Compte compte = compteRepository.findById(id).orElseThrow();

        return compteMapper.ENTITY_TO_DTO(compte);
    }

    @Override
    public ResponseCompteDto UpdateCompte(Long id, RequestCompteDto requestCompteDto) {
        Compte nv_compte = compteMapper.DTO_TO_ENTITY(requestCompteDto);
        Compte compte = compteRepository.findById(id).orElseThrow();

        if (nv_compte.getNom()!=null){
            compte.setNom(nv_compte.getNom());
        }
        if (nv_compte.getTel()!=null){
            compte.setTel(nv_compte.getTel());
        }
        if (nv_compte.getSolde()!=null){
            compte.setSolde(nv_compte.getSolde());
        }

        Compte savedCompte = compteRepository.save(compte);
        return compteMapper.ENTITY_TO_DTO(savedCompte);

    }

    @Override
    public void DeleteCompte(Long id) {
        compteRepository.deleteById(id);
    }

    @Override
    public ResponseCompteDto creditCompte(Long id, Double m) {
        Compte compte = compteRepository.findById(id).orElseThrow();
        compte.setSolde( compte.getSolde()+ m);

        Compte saved = compteRepository.save(compte);
        return compteMapper.ENTITY_TO_DTO(saved);
    }

    @Override
    public ResponseCompteDto debitCompte(Long id, Double m) {
        Compte compte = compteRepository.findById(id).orElseThrow();

        if(compte.getSolde() >= m){
            compte.setSolde( compte.getSolde() - m);
        }
        Compte saved = compteRepository.save(compte);
        return compteMapper.ENTITY_TO_DTO(saved);
    }
    }



