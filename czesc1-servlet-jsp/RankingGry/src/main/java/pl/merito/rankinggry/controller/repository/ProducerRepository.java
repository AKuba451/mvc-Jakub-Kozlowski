package pl.merito.rankinggry.controller.repository;

import pl.merito.rankinggry.controller.model.Producer;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

public class ProducerRepository {

    private final Map<Long, Producer> producers = new ConcurrentHashMap<>();
    private final AtomicLong nextId = new AtomicLong(1);

    public List<Producer> findAll () {
        return producers.values().stream().sorted(Comparator.comparing(Producer::getName)).toList();
    }

    public Optional<Producer> findById(Long id) {
        return Optional.ofNullable(producers.get(id));
    }

    public Producer save(Producer producer) {
        if (producer.getId() == null) {
            producer.setId(nextId.getAndIncrement());
        }
        producers.put(producer.getId(), producer);
        return producer;
    }
}