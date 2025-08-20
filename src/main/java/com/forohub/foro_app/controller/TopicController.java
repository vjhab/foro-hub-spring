package com.forohub.foro_app.controller;

import com.forohub.foro_app.entity.Topic;
import com.forohub.foro_app.repository.TopicRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/topicos")
public class TopicController {

    @Autowired
    private TopicRepository topicRepository;

    // CREATE - Crear nuevo tópico
    @PostMapping
    public Topic crearTopico(@RequestBody Topic topic) {
        return topicRepository.save(topic);
    }

    // READ - Mostrar todos los tópicos activos
    @GetMapping
    public List<Topic> listarTopicos() {
        return topicRepository.findByStatusTrue();
    }

    // READ - Mostrar tópico específico
    @GetMapping("/{id}")
    public Optional<Topic> obtenerTopico(@PathVariable Long id) {
        return topicRepository.findById(id);
    }

    // UPDATE - Actualizar tópico
    @PutMapping("/{id}")
    public Topic actualizarTopico(@PathVariable Long id, @RequestBody Topic topicActualizado) {
        return topicRepository.findById(id)
                .map(topic -> {
                    topic.setTitle(topicActualizado.getTitle());
                    topic.setMessage(topicActualizado.getMessage());
                    topic.setAuthor(topicActualizado.getAuthor());
                    topic.setCourse(topicActualizado.getCourse());
                    return topicRepository.save(topic);
                })
                .orElseGet(() -> {
                    topicActualizado.setId(id);
                    return topicRepository.save(topicActualizado);
                });
    }

    // DELETE - Eliminar tópico (borrado lógico)
    @DeleteMapping("/{id}")
    public void eliminarTopico(@PathVariable Long id) {
        topicRepository.findById(id).ifPresent(topic -> {
            topic.setStatus(false);
            topicRepository.save(topic);
        });
    }
}