package tn.esprit.backend.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.service.IEquipeService;

@ExtendWith(MockitoExtension.class)
class EquipeControllerTest {

    @Mock
    private IEquipeService equipeService;

    @InjectMocks
    private EquipeController equipeController;

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(equipeController).build();
    }

    private Equipe sample() {
        Equipe equipe = new Equipe();
        equipe.setId(1L);
        equipe.setNom("Alpha");
        equipe.setSpecialite("Java");
        return equipe;
    }

    @Test
    void add_returnsTheSavedTeam() throws Exception {
        when(equipeService.addEquipe(any(Equipe.class))).thenReturn(sample());

        mockMvc.perform(post("/equipe/add")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"nom\":\"Alpha\",\"specialite\":\"Java\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nom").value("Alpha"));
    }

    @Test
    void update_returnsTheUpdatedTeam() throws Exception {
        when(equipeService.updateEquipe(any(Equipe.class))).thenReturn(sample());

        mockMvc.perform(put("/equipe/update")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"id\":1,\"nom\":\"Alpha\",\"specialite\":\"Java\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void delete_callsTheService() throws Exception {
        mockMvc.perform(delete("/equipe/delete/1"))
                .andExpect(status().isOk());

        verify(equipeService).deleteEquipe(1L);
    }

    @Test
    void getById_returnsTheTeam() throws Exception {
        when(equipeService.getEquipeById(1L)).thenReturn(sample());

        mockMvc.perform(get("/equipe/get/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.specialite").value("Java"));
    }

    @Test
    void getAll_returnsEveryTeam() throws Exception {
        when(equipeService.getAllEquipes()).thenReturn(List.of(sample(), sample()));

        mockMvc.perform(get("/equipe/all"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));
    }

    @Test
    void getByEntreprise_returnsTheTeamsOfThatCompany() throws Exception {
        when(equipeService.getEquipesByEntreprise(5L)).thenReturn(List.of(sample()));

        mockMvc.perform(get("/equipe/by-entreprise/5"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1));
    }

    @Test
    void assignToEntreprise_returnsTheTeam() throws Exception {
        when(equipeService.assignEquipeToEntreprise(1L, 2L)).thenReturn(sample());

        mockMvc.perform(put("/equipe/assign-entreprise/1/2"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void assignToProjet_returnsTheTeam() throws Exception {
        when(equipeService.assignEquipeToProjet(1L, 3L)).thenReturn(sample());

        mockMvc.perform(put("/equipe/assign-projet/1/3"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));
    }
}
