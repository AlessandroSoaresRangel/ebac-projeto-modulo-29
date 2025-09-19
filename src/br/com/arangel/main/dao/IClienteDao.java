package br.com.arangel.main.dao;

import br.com.arangel.main.domain.Cliente;

import java.sql.SQLException;
import java.util.List;

public interface IClienteDao {
    Integer cadastrar(Cliente cliente) throws SQLException;
    Cliente consultar(String id);
    Integer excluir(Cliente cliente) throws SQLException;
    Integer atualizar(Cliente cliente, Cliente clienteModficado) throws SQLException;
    List<Cliente> buscarTodos();
}
