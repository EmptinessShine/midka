package com.example.midka.service.impl;

import com.example.midka.repository.CategoryRepository;
import com.example.midka.repository.ItemRepository;
import com.example.midka.service.ItemService;
import com.example.midka.dto.ItemDTO;
import com.example.midka.model.Category;
import com.example.midka.model.Item;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ItemServiceimpl implements ItemService {

    private final ItemRepository itemRepository;
    private final CategoryRepository categoryRepository;



    public ItemServiceimpl(ItemRepository itemRepository, CategoryRepository categoryRepository) {
        this.itemRepository = itemRepository;
        this.categoryRepository = categoryRepository;
    }

    @Override
    public List<Item> getAllItems() {
        return itemRepository.findAll();
    }

    @Override
    public Item getItemById(Long id) {
        return itemRepository.findById(id)
                .orElse(null);
    }

    @Override
    public Item createItemFromDTO(ItemDTO dto) {
        Category category = categoryRepository.findById(dto.getCategoryId())
                .orElse(null);

        Item item = new Item();
        item.setName(dto.getName());
        item.setPrice(dto.getPrice());
        item.setCategory(category);

        return itemRepository.save(item);
    }

    @Override
    public Item updateItem(Long id, ItemDTO dto) {
        Item item = getItemById(id);
        item.setName(dto.getName());
        item.setPrice(dto.getPrice());

        Category category = categoryRepository.findById(dto.getCategoryId())
                .orElse(null);
        item.setCategory(category);

        return itemRepository.save(item);
    }

    @Override
    public void deleteItem(Long id) {
        itemRepository.deleteById(id);
    }
}
