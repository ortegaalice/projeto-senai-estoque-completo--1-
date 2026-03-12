package br.senai.estoque.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Movimentacao {

 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
 private Long id;

 private String tipo;

 private int quantidade;

 private LocalDate data;

 @ManyToOne
 private Material material;

 public Long getId() {
  return id;
 }

 public void setId(Long id) {
  this.id = id;
 }

 public String getTipo() {
  return tipo;
 }

 public void setTipo(String tipo) {
  this.tipo = tipo;
 }

 public int getQuantidade() {
  return quantidade;
 }

 public void setQuantidade(int quantidade) {
  this.quantidade = quantidade;
 }

 public LocalDate getData() {
  return data;
 }

 public void setData(LocalDate data) {
  this.data = data;
 }

 public Material getMaterial() {
  return material;
 }

 public void setMaterial(Material material) {
  this.material = material;
 }

}