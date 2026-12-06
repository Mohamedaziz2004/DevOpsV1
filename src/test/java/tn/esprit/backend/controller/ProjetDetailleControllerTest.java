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

import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.service.IProjetDetailleService;

@ExtendWith(MockitoExtension.class)
class ProjetDetailleControllerTest {

    @Mock
    private IProjetDetailleService projetDetailleService;

    @InjectMocks
    private ProjetDetailleController projetDetailleController;

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(projetDetailleController).build();
    }

    private ProjetDetaille sample() {
        ProjetDetaille detail = new ProjetDetaille();
        detail.setId(1L);
        detail.setDescription("Desc");
        detail.setTechnologie("Spring");
        detail.setCoutProvisoire(1500.5);
        return detail;
    }

    @Test
    void add_returnsTheSavedDetail() throws Exception {
        when(projetDetailleService.addProjetDetaille(any(ProjetDetaille.class))).thenReturn(sample());

        mockMvc.perform(post("/projet-detaille/add")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"description\":\"Desc\",\"technologie\":\"Spring\",\"coutProvisoire\":1500.5}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.technologie").value("Spring"));
    }

    @Test
    void update_returnsTheUpdatedDetail() throws Exception {
        when(projetDetailleService.updateProjetDetaille(any(ProjetDetaille.class))).thenReturn(sample());

        mockMvc.perform(put("/projet-detaille/update")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"id\":1,\"description\":\"Desc\",\"technologie\":\"Spring\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void delete_callsTheService() throws Exception {
        mockMvc.perform(delete("/projet-detaille/delete/1"))
                .andExpect(status().isOk());

        verify(projetDetailleService).deleteProjetDetaille(1L);
    }

    @Test
    void getById_returnsTheDetail() throws Exception {
        when(projetDetailleService.getProjetDetailleById(1L)).thenReturn(sample());

        mockMvc.perform(get("/projet-detaille/get/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.description").value("Desc"));
    }

    @Test
    void getAll_returnsEveryDetail() throws Exception {
        when(projetDetailleService.getAllProjetsDetailles()).thenReturn(List.of(sample(), sample()));

        mockMvc.perform(get("/projet-detaille/all"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));
    }

    @Test
    void getByProjet_returnsTheDetailsOfThatProject() throws Exception {
        when(projetDetailleService.getProjetDetaillesByProjet(4L)).thenReturn(List.of(sample()));

        mockMvc.perform(get("/projet-detaille/by-projet/4"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1));
    }

    @Test
    void assignToProjet_returnsTheDetail() throws Exception {
        when(projetDetailleService.assignProjetDetailleToProjet(1L, 2L)).thenReturn(sample());

        mockMvc.perform(put("/projet-detaille/assign-projet/1/2"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));
    }
}
