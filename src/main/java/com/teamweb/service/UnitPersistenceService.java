package com.teamweb.service;

import com.teamweb.domain.Unit;
import com.teamweb.domain.exception.UnitNotFoundException;
import com.teamweb.persistence.UnitRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UnitPersistenceService {

    private final UnitRepository unitRepository;

    public void save(Unit unit) {
        unitRepository.save(unit);
    }

    public Unit findById(Long id) {
        return unitRepository
                .findById(id)
                .orElseThrow(() -> new UnitNotFoundException("Unit id is missing"));
    }

    public List<Unit> findAll() {
        return unitRepository.findAll();
    }

    public List<Unit> findBySerialNumber(String serialNumber) {
        return unitRepository
                .findAll().stream()
                .filter(unit -> unit.getSerialNumber()
                        .equals(serialNumber)
                ).toList();
    }

    public List<Unit> findByInventoryTag(String tag) {
        return unitRepository
                .findAll().stream()
                .filter(unit -> unit.getInventoryTag()
                        .equals(tag)
                ).toList();
    }
}
