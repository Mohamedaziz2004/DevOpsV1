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

import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.service.IProjetService;

@ExtendWith(MockitoExtension.class)
class ProjetControllerTest {

    @Mock
    private IProjetService projetService;

    @InjectMocks
    private ProjetController projetController;

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(projetController).build();
    }

    private Projet sample() {
        Projet projet = new Projet();
        projet.setId(1L);
        projet.setSujet("Gestion");
        return projet;
    }

    @Test
    void add_returnsTheSavedProject() throws Exception {
        when(projetService.addProjet(any(Projet.class))).thenReturn(sample());

        mockMvc.perform(post("/projet/add")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"sujet\":\"Gestion\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.sujet").value("Gestion"));
    }

    @Test
    void update_returnsTheUpdatedProject() throws Exception {
        when(projetService.updateProjet(any(Projet.class))).thenReturn(sample());

        mockMvc.perform(put("/projet/update")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"id\":1,\"sujet\":\"Gestion\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void delete_callsTheService() throws Exception {
        mockMvc.perform(delete("/projet/delete/1"))
                .andExpect(status().isOk());

        verify(projetService).deleteProjet(1L);
    }

    @Test
    void getById_returnsTheProject() throws Exception {
        when(projetService.getProjetById(1L)).thenReturn(sample());

        mockMvc.perform(get("/projet/get/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.sujet").value("Gestion"));
    }

    @Test
    void getAll_returnsEveryProject() throws Exception {
        when(projetService.getAllProjets()).thenReturn(List.of(sample(), sample()));

        mockMvc.perform(get("/projet/all"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));
    }
}
