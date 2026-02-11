package org.study.service.imp;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.study.dto.WareHouseDtoRq;
import org.study.dto.WareHouseDtoRs;
import org.study.entity.InventoryItem;
import org.study.entity.Warehouse;
import org.study.entity.util.WarehousStatus;
import org.study.mapper.WarehouseMapper;
import org.study.repository.WarehouseRepository;
import org.study.service.WarehouseService;
import org.study.util.exception.WarehouseNotFoundException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class WarehouseServiceImp implements WarehouseService {

    private final WarehouseRepository repository;
    private final WarehouseMapper mapper;


    @Override
    @Transactional
    public WareHouseDtoRs create(WareHouseDtoRq dto) {
        Warehouse entity = mapper.toEntity(dto);
        repository.save(entity);
        return mapper.toDto(entity);
    }

    @Override
    public List<WareHouseDtoRs> findAll() {
        return repository.findAll().stream()
                .map(mapper::toDto)
                .toList();
    }

    @Override
    public List<WareHouseDtoRs> findAllActive() {
        return repository.findAllByStatus(WarehousStatus.ACTIVE).stream()
                .map(mapper::toDto)
                .toList();
    }

    @Override
    public void changeStatus(long id, WarehousStatus status) {
        int success = repository.updateStatusById(id, status);
        if (success == 0) {
            throw new WarehouseNotFoundException();
        }
    }

    @Override
    @Transactional
    public void addItem(InventoryItem item, long warehouseId) {
        Warehouse warehouse = repository.findById(warehouseId).orElseThrow(WarehouseNotFoundException::new);
        warehouse.addInventoryItem(item);
        repository.save(warehouse);
    }
}
