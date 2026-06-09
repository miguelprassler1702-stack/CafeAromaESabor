package org.example.cafearomaesabor.controller;

import org.example.cafearomaesabor.model.Produto;
import org.example.cafearomaesabor.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/produto")
publ ic class ProdutoController {

    @Autowired
    private ProdutoRepository produtoRepository;

    @GetMapping
    public String listagemProdutos(Model model) {
        List<Produto> produtos = produtoRepository.findAll();
        model.addAttribute("produtos", produtos);
        return "produto/listagem";
    }

    @GetMapping("/form-inserir")
    public String formInserirProduto() {
        return "produto/form-inserir";
    }

    @PostMapping("/inserir")
    public String inserirProduto(@ModelAttribute Produto produto) {
        produtoRepository.save(produto);
        return "redirect:/produto";
    }

    @GetMapping("/form-alterar/{id}")
    public String formAlterarProduto(@PathVariable Long id, Model model) {
        Produto produto = produtoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado"));
        model.addAttribute("produto", produto);
        return "produto/form-alterar";
    }

    @PostMapping("/alterar")
    public String alterarProduto(@ModelAttribute Produto produto) {
        produtoRepository.save(produto);
        return "redirect:/produto";
    }

    @GetMapping("/deletar/{id}")
    public String deletarProduto(@PathVariable Long id) {
        produtoRepository.deleteById(id);
        return "redirect:/produto";
    }
}

