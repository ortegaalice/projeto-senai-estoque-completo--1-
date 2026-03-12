package br.senai.estoque.controller;

import br.senai.estoque.model.Material;
import br.senai.estoque.repository.MaterialRepository;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/materiais")
public class MaterialController {

 private final MaterialRepository repository;

 public MaterialController(MaterialRepository repository) {
  this.repository = repository;
 }

 @GetMapping
 public List<Material> listar() {
  return repository.findAll();
 }

 @PostMapping
 public Material salvar(@RequestBody Material material) {
  return repository.save(material);
 }

 @DeleteMapping("/{id}")
 public void deletar(@PathVariable Long id) {
  repository.deleteById(id);
 }
}