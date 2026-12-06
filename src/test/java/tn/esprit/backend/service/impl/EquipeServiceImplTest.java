package tn.esprit.backend.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.repository.EquipeRepository;
import tn.esprit.backend.repository.ProjetRepository;

@ExtendWith(MockitoExtension.class)
class EquipeServiceImplTest {

    @Mock
    private EquipeRepository equipeRepository;

    @Mock
    private EntrepriseRepository entrepriseRepository;

    @Mock
    private ProjetRepository projetRepository;

    @InjectMocks
    private EquipeServiceImpl equipeService;

    @Test
    void addEquipe_savesAndReturnsTheTeam() {
        Equipe equipe = new Equipe();
        when(equipeRepository.save(equipe)).thenReturn(equipe);

        assertSame(equipe, equipeService.addEquipe(equipe));
        verify(equipeRepository).save(equipe);
    }

    @Test
    void updateEquipe_savesAndReturnsTheTeam() {
        Equipe equipe = new Equipe();
        equipe.setId(1L);
        when(equipeRepository.save(equipe)).thenReturn(equipe);

        assertSame(equipe, equipeService.updateEquipe(equipe));
        verify(equipeRepository).save(equipe);
    }

    @Test
    void deleteEquipe_callsDeleteById() {
        equipeService.deleteEquipe(1L);

        verify(equipeRepository).deleteById(1L);
    }

    @Test
    void getEquipeById_whenFound_returnsIt() {
        Equipe equipe = new Equipe();
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe));

        assertSame(equipe, equipeService.getEquipeById(1L));
    }

    @Test
    void getEquipeById_whenMissing_returnsNull() {
        when(equipeRepository.findById(99L)).thenReturn(Optional.empty());

        assertNull(equipeService.getEquipeById(99L));
    }

    @Test
    void getAllEquipes_returnsEveryTeam() {
        when(equipeRepository.findAll()).thenReturn(List.of(new Equipe(), new Equipe()));

        assertEquals(2, equipeService.getAllEquipes().size());
    }

    @Test
    void getEquipesByEntreprise_returnsTheTeamsOfThatCompany() {
        when(equipeRepository.findByEntrepriseId(5L)).thenReturn(List.of(new Equipe()));

        assertEquals(1, equipeService.getEquipesByEntreprise(5L).size());
        verify(equipeRepository).findByEntrepriseId(5L);
    }

    @Test
    void assignEquipeToEntreprise_linksTheCompanyAndSaves() {
        Equipe equipe = new Equipe();
        Entreprise entreprise = new Entreprise();
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe));
        when(entrepriseRepository.findById(2L)).thenReturn(Optional.of(entreprise));
        when(equipeRepository.save(equipe)).thenReturn(equipe);

        Equipe result = equipeService.assignEquipeToEntreprise(1L, 2L);

        assertSame(entreprise, result.getEntreprise());
        verify(equipeRepository).save(equipe);
    }

    @Test
    void assignEquipeToProjet_addsTheProjectToTheTeamAndSaves() {
        // new Equipe() keeps the "= new ArrayList<>()" initializer, the builder would not
        Equipe equipe = new Equipe();
        Projet projet = new Projet();
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe));
        when(projetRepository.findById(3L)).thenReturn(Optional.of(projet));
        when(equipeRepository.save(equipe)).thenReturn(equipe);

        Equipe result = equipeService.assignEquipeToProjet(1L, 3L);

        assertTrue(result.getProjets().contains(projet));
        verify(equipeRepository).save(equipe);
    }
}
