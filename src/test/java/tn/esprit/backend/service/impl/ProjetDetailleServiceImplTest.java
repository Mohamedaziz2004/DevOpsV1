package tn.esprit.backend.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.repository.ProjetDetailleRepository;
import tn.esprit.backend.repository.ProjetRepository;

@ExtendWith(MockitoExtension.class)
class ProjetDetailleServiceImplTest {

    @Mock
    private ProjetDetailleRepository projetDetailleRepository;

    @Mock
    private ProjetRepository projetRepository;

    @InjectMocks
    private ProjetDetailleServiceImpl projetDetailleService;

    @Test
    void addProjetDetaille_savesAndReturnsIt() {
        ProjetDetaille detail = new ProjetDetaille();
        when(projetDetailleRepository.save(detail)).thenReturn(detail);

        assertSame(detail, projetDetailleService.addProjetDetaille(detail));
        verify(projetDetailleRepository).save(detail);
    }

    @Test
    void updateProjetDetaille_savesAndReturnsIt() {
        ProjetDetaille detail = new ProjetDetaille();
        detail.setId(1L);
        when(projetDetailleRepository.save(detail)).thenReturn(detail);

        assertSame(detail, projetDetailleService.updateProjetDetaille(detail));
        verify(projetDetailleRepository).save(detail);
    }

    @Test
    void deleteProjetDetaille_callsDeleteById() {
        projetDetailleService.deleteProjetDetaille(1L);

        verify(projetDetailleRepository).deleteById(1L);
    }

    @Test
    void getProjetDetailleById_whenFound_returnsIt() {
        ProjetDetaille detail = new ProjetDetaille();
        when(projetDetailleRepository.findById(1L)).thenReturn(Optional.of(detail));

        assertSame(detail, projetDetailleService.getProjetDetailleById(1L));
    }

    @Test
    void getProjetDetailleById_whenMissing_returnsNull() {
        when(projetDetailleRepository.findById(99L)).thenReturn(Optional.empty());

        assertNull(projetDetailleService.getProjetDetailleById(99L));
    }

    @Test
    void getAllProjetsDetailles_returnsEveryDetail() {
        when(projetDetailleRepository.findAll())
                .thenReturn(List.of(new ProjetDetaille(), new ProjetDetaille()));

        assertEquals(2, projetDetailleService.getAllProjetsDetailles().size());
    }

    @Test
    void getProjetDetaillesByProjet_returnsTheDetailsOfThatProject() {
        when(projetDetailleRepository.findByProjetId(4L)).thenReturn(List.of(new ProjetDetaille()));

        assertEquals(1, projetDetailleService.getProjetDetaillesByProjet(4L).size());
        verify(projetDetailleRepository).findByProjetId(4L);
    }

    @Test
    void assignProjetDetailleToProjet_linksTheProjectAndSaves() {
        ProjetDetaille detail = new ProjetDetaille();
        Projet projet = new Projet();
        when(projetDetailleRepository.findById(1L)).thenReturn(Optional.of(detail));
        when(projetRepository.findById(2L)).thenReturn(Optional.of(projet));
        when(projetDetailleRepository.save(detail)).thenReturn(detail);

        ProjetDetaille result = projetDetailleService.assignProjetDetailleToProjet(1L, 2L);

        assertSame(projet, result.getProjet());
        verify(projetDetailleRepository).save(detail);
    }
}
