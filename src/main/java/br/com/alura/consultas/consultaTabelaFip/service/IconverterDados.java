package br.com.alura.consultas.consultaTabelaFip.service;

public interface IconverterDados {
    <T> T obterDados (String Json, Class<T> classe);
}
