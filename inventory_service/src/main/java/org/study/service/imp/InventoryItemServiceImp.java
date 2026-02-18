package org.study.service.imp;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.study.dto.InventoryItemDtoRq;
import org.study.dto.InventoryItemDtoRs;
import org.study.entity.InventoryItem;
import org.study.mapper.InventoryItemMapper;
import org.study.repository.InventoryItemRepository;
import org.study.service.InventoryItemService;
import org.study.service.WarehouseService;
import org.study.util.exception.ItemNotFoundException;

import java.util.List;

/**
 * Реализация сервиса InventoryItemService.
 */
@Service
@RequiredArgsConstructor
public class InventoryItemServiceImp implements InventoryItemService {

    private final InventoryItemRepository repository;
    private final WarehouseService warehouseService;
    private final InventoryItemMapper mapper;

    /**
     * Создает новую складскую позицию и привязывает ее к складу.
     */
    @Override
    public InventoryItemDtoRs create(InventoryItemDtoRq dto) {
        InventoryItem item = repository.save(mapper.toEntity(dto));
        warehouseService.addItem(item, dto.getWarehouseId());
        return mapper.toDto(item);
    }

    /**
     * Возвращает все складские позиции.
     */
    @Override
    public List<InventoryItemDtoRs> findAll() {
        return repository.findAll().stream()
                .map(mapper::toDto)
                .toList();
    }

    /**
     * Находит позицию по идентификатору товара.
     */
    @Override
    public InventoryItem findByProductId(long productId) {
        return repository.findFirstByProductId(productId).orElseThrow(ItemNotFoundException::new);
    }

    /**
     * Увеличивает зарезервированное количество товара.
     */
    @Override
    public void reserveItem(long id, long count) {
        repository.increaseReservedQuantity(id, count);
    }

    /**
     * Уменьшает зарезервированное количество товара.
     */
    @Override
    public void cancelReservation(long id, long count) {
        repository.safeDecreaseReservedQuantity(id, count);
    }
}
