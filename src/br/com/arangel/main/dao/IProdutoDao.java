package br.com.arangel.main.dao;

import br.com.arangel.main.domain.Produto;

import java.sql.SQLException;
import java.util.List;

public interface IProdutoDao {
    Produto consultar(String id) throws SQLException;
    Integer cadastrar(Produto produto) throws SQLException;
    Integer excluir(Produto produto) throws SQLException;
    List<Produto> buscarTodos() throws SQLException;
    Integer atualizar(Produto produtoModificado, Produto produto) throws SQLException;
}
