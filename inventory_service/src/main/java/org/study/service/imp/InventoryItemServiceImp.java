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

@Service
@RequiredArgsConstructor
public class InventoryItemServiceImp implements InventoryItemService {

    private final InventoryItemRepository repository;
    private final WarehouseService warehouseService;
    private final InventoryItemMapper mapper;

    @Override
    public InventoryItemDtoRs create(InventoryItemDtoRq dto) {
        InventoryItem item = repository.save(mapper.toEntity(dto));
        warehouseService.addItem(item, dto.getWarehouseId());
        return mapper.toDto(item);
    }

    @Override
    public List<InventoryItemDtoRs> findAll() {
        return repository.findAll().stream()
                .map(mapper::toDto)
                .toList();
    }

    @Override
    public InventoryItem findByProductId(long productId) {
        return repository.findFirstByProductId(productId).orElseThrow(ItemNotFoundException::new);
    }

    @Override
    public void reserveItem(long id, long count) {
        repository.increaseReservedQuantity(id, count);
    }

    @Override
    public void cancelReservation(long id, long count) {
        repository.safeDecreaseReservedQuantity(id, count);
    }
}
