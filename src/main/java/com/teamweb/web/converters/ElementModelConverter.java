package com.teamweb.web.converters;

import com.teamweb.domain.ElementModel;
import com.teamweb.web.dto.ElementModelDTO;
import org.springframework.stereotype.Component;

@Component
public class ElementModelConverter {

    public ElementModel toDomain(ElementModelDTO dto) {
        ElementModel result = new ElementModel();

        if (dto.getId() != null) {
            result.setId(dto.getId());
        }

        if (dto.getAvailable() != null) {
            result.setAvailable(Long.parseLong(dto.getAvailable()));
        }

        if (dto.getLoaned() != null) {
            result.setLoaned(Long.parseLong(dto.getLoaned()));
        }

        result.setModel(dto.getModel());
        result.setName(dto.getName());
        result.setCategory(dto.getCategory());
        result.setTotalAmount(Long.parseLong(dto.getTotalAmount()));
        result.setDatasheetUrl(dto.getDatasheetUrl());
        result.setImageUrl(dto.getImageUrl());


        return result;
    }

    public ElementModelDTO toDto(ElementModel model) {
        ElementModelDTO result = new ElementModelDTO();

        if (model.getId() != null) {
            result.setId(model.getId());
        }

        if (model.getAvailable() != null) {
            result.setAvailable(model.getAvailable().toString());
        }

        if (model.getLoaned() != null) {
            result.setLoaned(model.getLoaned().toString());
        }

        result.setModel(model.getModel());
        result.setName(model.getName());
        result.setCategory(model.getCategory());
        result.setTotalAmount(model.getTotalAmount().toString());
        result.setDatasheetUrl(model.getDatasheetUrl());
        result.setImageUrl(model.getImageUrl());

        return result;
    }

}
