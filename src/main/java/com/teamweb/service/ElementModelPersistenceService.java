package com.teamweb.service;

import com.teamweb.domain.ElementModel;
import com.teamweb.domain.enums.ElementCategory;
import com.teamweb.domain.enums.PinName;
import com.teamweb.domain.exception.ElementModelNotFoundException;
import com.teamweb.persistence.ElementModelRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ElementModelPersistenceService {

    private final ElementModelRepository elementModelRepository;

    public void save(ElementModel elementModel) {
        elementModelRepository.save(elementModel);
    }

    public Iterable<ElementModel> findAll() {
        return elementModelRepository.findAll();
    }

    public ElementModel findById(Long id) {
        return elementModelRepository
                .findById(id)
                .orElseThrow(() -> new ElementModelNotFoundException("Element id is missing"));
    }

    public ElementModel findByModel(String model) {
        return elementModelRepository
                .findByModel(model)
                .orElseThrow(() -> new ElementModelNotFoundException("Element model is missing"));
    }

    public List<ElementModel> findByCategory(ElementCategory category) {
        return elementModelRepository
                .findAll().stream()
                .filter(element -> element.getCategory()
                        .equals(category)
                ).toList();
    }

    public List<ElementModel> findByPins(List<PinName> pins) {
        return elementModelRepository
                .findAll().stream()
                .filter(element -> new HashSet<>(element.getPins())
                        .containsAll(pins)
                ).toList();
    }

    public void deleteById(Long id) {
        elementModelRepository.deleteById(id);
    }
}
