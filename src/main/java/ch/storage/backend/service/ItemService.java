package ch.storage.backend.service;

import ch.storage.backend.model.Item;
import ch.storage.backend.repository.ItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ItemService {

    private final ItemRepository repo;

    @Autowired
    public ItemService(ItemRepository repo) {
        this.repo = repo;
    }

    public Page<Item> findAll(Pageable pageable) {
        return repo.findAll(pageable);
    }

    public Optional<Item> findById(Long id) {
        return repo.findById(id);
    }

    public Item save(Item item) {
        return repo.save(item);
    }

    public boolean existsByName(String name) {
        return repo.existsByName(name);
    }

    public boolean existsById(Long id) {
        return repo.existsById(id);
    }

    public void deleteById(Long id) {
        repo.deleteById(id);
    }
}
