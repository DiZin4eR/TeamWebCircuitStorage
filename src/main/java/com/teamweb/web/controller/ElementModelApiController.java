package com.teamweb.web.controller;

import com.teamweb.persistence.ElementModelRepository;
import com.teamweb.web.dto.ElementModelDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/element-model")
@RequiredArgsConstructor
public class ElementModelApiController {

    private final ElementModelRepository elementModelRepository;

    @GetMapping("/search")
    public List<ElementModelDTO> search(@RequestParam String query) {
        return elementModelRepository
                .findByNameContainingIgnoreCaseOrModelContainingIgnoreCase(query, query)
                .stream()
                .map(elementModel -> new ElementModelDTO(
                        elementModel.getId(),
                        elementModel.getName(),
                        elementModel.getModel()
                        ))
                .toList();
    }
}
