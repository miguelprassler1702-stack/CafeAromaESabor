package org.example.cafearomaesabor.controller;

import org.example.cafearomaesabor.model.MovimentacaoEstoque;
import org.example.cafearomaesabor.model.Produto;
import org.example.cafearomaesabor.repository.MovimentacaoEstoqueRepository;
import org.example.cafearomaesabor.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/estoque")
public class EstoqueController {

    @Autowired
    private MovimentacaoEstoqueRepository movimentacaoEstoqueRepository;

    @Autowired
    private ProdutoRepository produtoRepository;

    @GetMapping
    public String movimentacao(Model model) {
        List<Produto> produtos = produtoRepository.findAll();
        List<MovimentacaoEstoque> movimentacoes = movimentacaoEstoqueRepository.findAll();
        model.addAttribute("produtos", produtos);
        model.addAttribute("movimentacoes", movimentacoes);
        return "estoque/movimentacao";
    }

    @PostMapping("/registrar-movimentacao")
    public String registrarMovimentacao(
            @RequestParam Long produtoId,
            @RequestParam String tipo,
            @RequestParam Integer quantidade,
            @RequestParam(required = false) String observacao) {

        Produto produto = produtoRepository.findById(produtoId)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado"));

        MovimentacaoEstoque movimentacao = new MovimentacaoEstoque();
        movimentacao.setProduto(produto);
        movimentacao.setTipo(MovimentacaoEstoque.TipoMovimentacao.valueOf(tipo.toUpperCase()));
        movimentacao.setQuantidade(quantidade);
        movimentacao.setObservacao(observacao);

        // Usuário fixo para simplificação (ID 1)
        // Em produção, pegaria do usuário logado na sessão
        movimentacao.setUsuario(null);

        // Atualizar estoque do produto
        if (tipo.equalsIgnoreCase("ENTRADA")) {
            produto.setQuantidadeEstoque(produto.getQuantidadeEstoque() + quantidade);
        } else if (tipo.equalsIgnoreCase("SAIDA")) {
            if (produto.getQuantidadeEstoque() >= quantidade) {
                produto.setQuantidadeEstoque(produto.getQuantidadeEstoque() - quantidade);
            } else {
                throw new RuntimeException("Quantidade insuficiente em estoque");
            }
        }

        produtoRepository.save(produto);
        movimentacaoEstoqueRepository.save(movimentacao);

        return "redirect:/estoque";
    }
}

