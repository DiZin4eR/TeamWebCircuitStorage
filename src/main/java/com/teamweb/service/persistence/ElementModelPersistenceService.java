package com.teamweb.service.persistence;

import com.teamweb.domain.ElementModel;
import com.teamweb.domain.exception.ElementModelNotFoundException;
import com.teamweb.persistence.ElementModelRepository;
import com.teamweb.web.dto.ElementModelDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ElementModelPersistenceService {

    private final ElementModelRepository elementModelRepository;

    public void save(ElementModel elementModel) {
        elementModelRepository.save(elementModel);
    }

    public List<ElementModel> findAll() {
        return elementModelRepository.findAll();
    }

    public ElementModel findById(Long id) {
        return elementModelRepository
                .findById(id)
                .orElseThrow(() -> new ElementModelNotFoundException("Element id is missing"));
    }

    public void update(ElementModelDTO elementModelDTO) {

        ElementModel existing = findById(elementModelDTO.getId());

        long newTotal = Long.parseLong(elementModelDTO.getTotalAmount());

        if (newTotal < existing.getLoaned()) {
            throw new IllegalArgumentException(
                    "Total amount cannot be lower than already loaned units (" + existing.getLoaned() + ")"
            );
        }

        existing.setName(elementModelDTO.getName());
        existing.setModel(elementModelDTO.getModel());
        existing.setCategory(elementModelDTO.getCategory());
        existing.setDatasheetUrl(elementModelDTO.getDatasheetUrl());
        existing.setImageUrl(elementModelDTO.getImageUrl());
        existing.setTotalAmount(newTotal);

        save(existing);

    }

    public void deleteById(Long id) {
        elementModelRepository.deleteById(id);
    }

    public List<ElementModel> findLatest(int limit) {
        List<ElementModel> all = elementModelRepository.findAllByOrderByCreatedAtDesc();
        return all.subList(0, Math.min(limit, all.size()));
    }

    public List<ElementModel> search(String query) {
        return elementModelRepository.search(query.toLowerCase());
    }
}
