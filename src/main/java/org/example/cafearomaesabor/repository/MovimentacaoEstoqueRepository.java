package org.example.cafearomaesabor.repository;

import org.example.cafearomaesabor.model.MovimentacaoEstoque;
import org.example.cafearomaesabor.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface MovimentacaoEstoqueRepository extends JpaRepository<MovimentacaoEstoque, Long> {

    List<MovimentacaoEstoque> findByProduto(Produto produto);

    List<MovimentacaoEstoque> findByProdutoOrderByDataHoraDesc(Produto produto);

    List<MovimentacaoEstoque> findByDataHoraBetween(LocalDateTime inicio, LocalDateTime fim);

    List<MovimentacaoEstoque> findByTipo(MovimentacaoEstoque.TipoMovimentacao tipo);
}
