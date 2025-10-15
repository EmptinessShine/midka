package com.example.midka.service;

import com.example.midka.dto.ItemDTO;
import com.example.midka.model.Item;

import java.util.List;

public interface ItemService {


    List<Item> getAllItems();

    Item getItemById(Long id);

    Item createItemFromDTO(ItemDTO dto);

    Item updateItem(Long id, ItemDTO dto);

    void deleteItem(Long id);
}
