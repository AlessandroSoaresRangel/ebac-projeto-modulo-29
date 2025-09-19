package br.com.arangel.main.dao;

import br.com.arangel.main.dao.jdbc.ConnectionFactory;
import br.com.arangel.main.domain.Cliente;
import br.com.arangel.main.domain.Produto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProdutoDao implements IProdutoDao{

    @Override
    public Produto consultar(String id) throws SQLException {
        Connection connection = null;
        PreparedStatement statement = null;

        try {
            connection = ConnectionFactory.getConnection();
            statement = connection.prepareStatement(
                    "select * from produto where codigo = ?");
            statement.setString(1, id);

            ResultSet resultSet = statement.executeQuery();
            if(resultSet.next()) {
                Produto produto = new Produto();
                produto.setCodigo(resultSet.getString("codigo"));
                produto.setNome(resultSet.getString("nome"));
                produto.setPreco(resultSet.getFloat("preco"));
                produto.setId(resultSet.getLong("id"));

                return produto;
            }

            return null;


        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            if (statement != null && !statement.isClosed()) {
                statement.close();
            }
            if(connection != null && !connection.isClosed()) {
                connection.close();
            }
        }
    }

    @Override
    public Integer cadastrar(Produto produto) throws SQLException {
        Connection connection = null;
        PreparedStatement statement = null;

        try {
            connection = ConnectionFactory.getConnection();
            statement = connection.prepareStatement(
                    "insert into produto(nome, preco, codigo) values (?, ?, ?)");
            statement.setString(1, produto.getNome());
            statement.setFloat(2, produto.getPreco());
            statement.setString(3, produto.getCodigo());

            return statement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            if (statement != null && !statement.isClosed()) {
                statement.close();
            }
            if(connection != null && !connection.isClosed()) {
                connection.close();
            }
        }
    }

    @Override
    public Integer excluir(Produto produto) throws SQLException {
        Connection connection = null;
        PreparedStatement statement = null;

        try{
        connection = ConnectionFactory.getConnection();
        statement = connection.prepareStatement(
                "delete from produto where codigo = ?");
        statement.setString(1, produto.getCodigo());

        return statement.executeUpdate();
    } catch (SQLException e) {
        throw new RuntimeException(e);
    } finally {
        if (statement != null && !statement.isClosed()) {
            statement.close();
        }
        if(connection != null && !connection.isClosed()) {
            connection.close();
        }
    }
    }

    @Override
    public List<Produto> buscarTodos() throws SQLException {
        Connection connection = null;
        PreparedStatement statement = null;

        try {
            connection = ConnectionFactory.getConnection();
            statement = connection.prepareStatement(
                    "select * from produto");

            ResultSet resultSet = statement.executeQuery();
            if(resultSet.next()) {
                List<Produto> produtos = new ArrayList<>();
                while(resultSet.next()) {
                    Produto produto = new Produto();
                    produto.setCodigo(resultSet.getString("codigo"));
                    produto.setNome(resultSet.getString("nome"));
                    produto.setPreco(resultSet.getFloat("preco"));
                    produto.setId(resultSet.getLong("id"));

                    produtos.add(produto);
                }
                return produtos;
            }

            return null;


        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            if (statement != null && !statement.isClosed()) {
                statement.close();
            }
            if(connection != null && !connection.isClosed()) {
                connection.close();
            }
        }
    }

    @Override
    public Integer atualizar(Produto produtoModificado, Produto produto) throws SQLException {
        Connection connection = null;
        PreparedStatement statement = null;

        try{
            connection = ConnectionFactory.getConnection();
            statement = connection.prepareStatement(
                    "update produto set nome = ?, preco = ?, codigo = ? where codigo = ?");
            statement.setString(1, produtoModificado.getNome());
            statement.setFloat(2, produtoModificado.getPreco());
            statement.setString(3, produtoModificado.getCodigo());
            statement.setString(4, produto.getCodigo());
            return statement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            if (statement != null && !statement.isClosed()) {
                statement.close();
            }
            if(connection != null && !connection.isClosed()) {
                connection.close();
            }
        }
    }
}
