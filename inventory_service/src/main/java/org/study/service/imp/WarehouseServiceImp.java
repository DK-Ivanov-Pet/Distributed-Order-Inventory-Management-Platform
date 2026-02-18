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

/**
 * Реализация сервиса WarehouseService.
 */
@Service
@RequiredArgsConstructor
public class WarehouseServiceImp implements WarehouseService {

    private final WarehouseRepository repository;
    private final WarehouseMapper mapper;

    /**
     * Создает новый склад.
     */
    @Override
    @Transactional
    public WareHouseDtoRs create(WareHouseDtoRq dto) {
        Warehouse entity = mapper.toEntity(dto);
        repository.save(entity);
        return mapper.toDto(entity);
    }

    /**
     * Возвращает список всех складов.
     */
    @Override
    public List<WareHouseDtoRs> findAll() {
        return repository.findAll().stream()
                .map(mapper::toDto)
                .toList();
    }

    /**
     * Возвращает список активных складов.
     */
    @Override
    public List<WareHouseDtoRs> findAllActive() {
        return repository.findAllByStatus(WarehousStatus.ACTIVE).stream()
                .map(mapper::toDto)
                .toList();
    }

    /**
     * Изменяет статус склада.
     */
    @Override
    public void changeStatus(long id, WarehousStatus status) {
        int success = repository.updateStatusById(id, status);
        if (success == 0) {
            throw new WarehouseNotFoundException();
        }
    }

    /**
     * Добавляет складскую позицию к складу.
     */
    @Override
    @Transactional
    public void addItem(InventoryItem item, long warehouseId) {
        Warehouse warehouse = repository.findById(warehouseId).orElseThrow(WarehouseNotFoundException::new);
        warehouse.addInventoryItem(item);
        repository.save(warehouse);
    }
}
