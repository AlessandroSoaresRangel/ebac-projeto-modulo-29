package br.com.arangel.main.dao;

import br.com.arangel.main.dao.jdbc.ConnectionFactory;
import br.com.arangel.main.domain.Cliente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class ClienteDao implements IClienteDao{
    @Override
    public Integer cadastrar(Cliente cliente) throws SQLException {
        Connection connection = null;
        PreparedStatement statement = null;
        try{
            connection = ConnectionFactory.getConnection();
            String sql = "insert into cliente(nome, codigo) values(?, ?)";

            statement = connection.prepareStatement(sql);
            statement.setString(1, cliente.getNome());
            statement.setString(2, cliente.getCodigo());
            return statement.executeUpdate();

        } catch (Exception e) {
            throw new RuntimeException("Error attempt to create a client",e);
        }finally {
            if(statement != null && !statement.isClosed()){
                statement.close();
            }
            if (connection != null && !connection.isClosed()) {
                connection.close();
            }
        }

    }

    @Override
    public Cliente consultar(String id) {
        Connection connection;
        PreparedStatement statement;
        ResultSet resultSet;
        try {
            connection = ConnectionFactory.getConnection();
            statement = connection.prepareStatement("select * from cliente where codigo = ?");
            statement.setString(1, id);
            resultSet = statement.executeQuery();
            if (resultSet.next()) {
                Cliente cliente = new Cliente();
                cliente.setId(resultSet.getLong("id"));
                cliente.setNome(resultSet.getString("nome"));
                cliente.setCodigo(resultSet.getString("codigo"));
                return cliente;
            }
            return null;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Integer excluir(Cliente cliente) throws SQLException {
        Connection connection = null;
        PreparedStatement statement = null;
        try{
            connection = ConnectionFactory.getConnection();
            String sql = "delete from cliente where codigo = ?";

            statement = connection.prepareStatement(sql);
            statement.setString(1, cliente.getCodigo());
            return statement.executeUpdate();

        } catch (Exception e) {
            throw new RuntimeException("Error attempt to delete a client",e);
        }finally {
            if(statement != null && !statement.isClosed()){
                statement.close();
            }
            if (connection != null && !connection.isClosed()) {
                connection.close();
            }
        }
    }

    @Override
    public Integer atualizar(Cliente cliente, Cliente clienteModificado) throws SQLException {
        Connection connection = null;
        PreparedStatement statement = null;
        try{
            connection = ConnectionFactory.getConnection();
            String sql = "update cliente set nome = ?,codigo = ? where codigo = ?";

            statement = connection.prepareStatement(sql);
            statement.setString(1, clienteModificado.getNome());
            statement.setString(2, clienteModificado.getCodigo());
            statement.setString(3, cliente.getCodigo());
            return statement.executeUpdate();

        } catch (Exception e) {
            throw new RuntimeException("Error attempt to update a client",e);
        }finally {
            if(statement != null && !statement.isClosed()){
                statement.close();
            }
            if (connection != null && !connection.isClosed()) {
                connection.close();
            }
        }

    }

    @Override
    public List<Cliente> buscarTodos() {
        Connection connection;
        PreparedStatement statement;
        ResultSet resultSet;
        try {
            connection = ConnectionFactory.getConnection();
            statement = connection.prepareStatement("select * from cliente");
            resultSet = statement.executeQuery();
            if (resultSet.next()) {
                List<Cliente> clientes = new ArrayList<>();
                while (resultSet.next()) {
                    Cliente cliente = new Cliente();
                    cliente.setId(resultSet.getLong("id"));
                    cliente.setNome(resultSet.getString("nome"));
                    cliente.setCodigo(resultSet.getString("codigo"));
                    clientes.add(cliente);
                }
                return clientes;
            }
            return null;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


}
