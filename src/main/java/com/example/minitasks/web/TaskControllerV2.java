package com.example.minitasks.web;

import com.example.minitasks.dto.CreateTaskDTO;
import com.example.minitasks.model.SimpleTask;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/v2")
public class TaskControllerV2 {

    private final List<SimpleTask> inMemory = new ArrayList<>();
    private final AtomicLong sequence = new AtomicLong(0);

    @GetMapping("/tasks")
    public ResponseEntity<List<SimpleTask>> list() {
        return ResponseEntity.ok(inMemory);
    }

    @GetMapping("/tasks/{id}")
    public ResponseEntity<SimpleTask> get(@PathVariable("id") Long id) {
        return inMemory.stream()
                .filter(task -> task.getId().equals(id))
                .findFirst()
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping("/tasks")
    public ResponseEntity<SimpleTask> create(@Valid @RequestBody CreateTaskDTO dto) {
        SimpleTask task = new SimpleTask(sequence.incrementAndGet(), dto.title(), false);
        inMemory.add(task);
        URI location = URI.create("/v2/tasks/" + task.getId());
        return ResponseEntity.created(location).body(task);
    }
}
