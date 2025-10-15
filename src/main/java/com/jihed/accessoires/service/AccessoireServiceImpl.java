package com.jihed.accessoires.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.jihed.accessoires.dto.AccessoireDTO;
import com.jihed.accessoires.entities.Accessoire;
import com.jihed.accessoires.entities.Marque;
import com.jihed.accessoires.repos.AccessoireRepository;
import com.jihed.accessoires.repos.MarqueRepository;

@Service
public class AccessoireServiceImpl implements AccessoireService {

    @Autowired
    AccessoireRepository accessoireRepository;

    @Autowired
    MarqueRepository marqueRepository;

    @Override
    public AccessoireDTO saveAccessoire(AccessoireDTO a) {
        return convertEntityToDto(accessoireRepository.save(convertDtoToEntity(a)));
    }

    @Override
    public AccessoireDTO updateAccessoire(AccessoireDTO a) {
        return convertEntityToDto(accessoireRepository.save(convertDtoToEntity(a)));
    }

    @Override
    public void deleteAccessoire(Accessoire a) {
        accessoireRepository.delete(a);
    }

    @Override
    public void deleteAccessoireById(Long id) {
        accessoireRepository.deleteById(id);
    }

    @Override
    public AccessoireDTO getAccessoire(Long id) {
        return convertEntityToDto(accessoireRepository.findById(id).orElse(null));
    }

    @Override
    public List<AccessoireDTO> getAllAccessoire() {
        return accessoireRepository.findAll()
                .stream()
                .map(this::convertEntityToDto)
                .collect(Collectors.toList());
    }

    @Override
    public Page<Accessoire> getAllAccessoireParPage(int page, int size) {
        return accessoireRepository.findAll(PageRequest.of(page, size));
    }

    @Override
    public List<Accessoire> findByNomAccess(String nom) {
        return accessoireRepository.findByNomAccess(nom);
    }

    @Override
    public List<Accessoire> findByNomAccessContains(String nom) {
        return accessoireRepository.findByNomAccessContains(nom);
    }

    @Override
    public List<Accessoire> findByNomPrix(String nom, Double prix) {
        return accessoireRepository.findByNomPrix(nom, prix);
    }

    @Override
    public List<Accessoire> findByMarque(Marque marque) {
        return accessoireRepository.findByMarque(marque);
    }

    @Override
    public List<Accessoire> findByMarqueIdMar(Long id) {
        return accessoireRepository.findByMarqueIdMar(id);
    }

    @Override
    public List<Accessoire> findByOrderByNomAccessAsc() {
        return accessoireRepository.findByOrderByNomAccessAsc();
    }

    @Override
    public List<Accessoire> trierAccessoireNomsPrix() {
        return accessoireRepository.trierAccessoireNomsPrix();
    }

    @Override
    public List<Marque> getAllMarques() {
        return marqueRepository.findAll();
    }

    public AccessoireDTO convertEntityToDto(Accessoire a) {
        if (a == null) return null;

        AccessoireDTO dto = new AccessoireDTO();
        dto.setIdAccess(a.getIdAccess());
        dto.setNomAccess(a.getNomAccess());
        dto.setCouleurAccess(a.getCouleurAccess());
        dto.setPrixAccess(a.getPrixAccess());
        dto.setDateSortieAccess(a.getDateSortieAccess());
        dto.setMarque(a.getMarque());

        if (a.getMarque() != null) {
            dto.setNomMar(a.getMarque().getNomMar());
        }

        return dto;
    }

    @Override
    public Accessoire convertDtoToEntity(AccessoireDTO dto) {
        if (dto == null) return null;

        Accessoire a = new Accessoire();
        a.setIdAccess(dto.getIdAccess());
        a.setNomAccess(dto.getNomAccess());
        a.setCouleurAccess(dto.getCouleurAccess());
        a.setPrixAccess(dto.getPrixAccess());
        a.setDateSortieAccess(dto.getDateSortieAccess());
        a.setMarque(dto.getMarque());

        return a;
    }
}
