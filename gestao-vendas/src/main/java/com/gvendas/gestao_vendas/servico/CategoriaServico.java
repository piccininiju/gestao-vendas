package com.gvendas.gestao_vendas.servico;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.gvendas.gestao_vendas.entidades.Categoria;
import com.gvendas.gestao_vendas.repositorio.CategoriaRepositorio;

@Service
public class CategoriaServico {

    @Autowired
    private CategoriaRepositorio categoriaRepositorio;

    public List<Categoria> listarTodas() {
        return categoriaRepositorio.findAll();
    }

    public Optional<Categoria> buscarPorId(Long id) {
        return categoriaRepositorio.findById(id);
    }
}
