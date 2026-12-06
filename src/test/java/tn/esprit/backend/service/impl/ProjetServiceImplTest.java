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
import tn.esprit.backend.repository.ProjetRepository;

@ExtendWith(MockitoExtension.class)
class ProjetServiceImplTest {

    @Mock
    private ProjetRepository projetRepository;

    @InjectMocks
    private ProjetServiceImpl projetService;

    @Test
    void addProjet_savesAndReturnsTheProject() {
        Projet projet = new Projet();
        projet.setSujet("Gestion");
        when(projetRepository.save(projet)).thenReturn(projet);

        assertSame(projet, projetService.addProjet(projet));
        verify(projetRepository).save(projet);
    }

    @Test
    void updateProjet_savesAndReturnsTheProject() {
        Projet projet = new Projet();
        projet.setId(1L);
        when(projetRepository.save(projet)).thenReturn(projet);

        assertSame(projet, projetService.updateProjet(projet));
        verify(projetRepository).save(projet);
    }

    @Test
    void deleteProjet_callsDeleteById() {
        projetService.deleteProjet(1L);

        verify(projetRepository).deleteById(1L);
    }

    @Test
    void getProjetById_whenFound_returnsIt() {
        Projet projet = new Projet();
        when(projetRepository.findById(1L)).thenReturn(Optional.of(projet));

        assertSame(projet, projetService.getProjetById(1L));
    }

    @Test
    void getProjetById_whenMissing_returnsNull() {
        when(projetRepository.findById(99L)).thenReturn(Optional.empty());

        assertNull(projetService.getProjetById(99L));
    }

    @Test
    void getAllProjets_returnsEveryProject() {
        when(projetRepository.findAll()).thenReturn(List.of(new Projet(), new Projet()));

        assertEquals(2, projetService.getAllProjets().size());
    }
}
