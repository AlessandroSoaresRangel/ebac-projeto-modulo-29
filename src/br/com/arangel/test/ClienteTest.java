package br.com.arangel.test;

import br.com.arangel.main.domain.Cliente;
import br.com.arangel.main.dao.ClienteDao;
import br.com.arangel.main.dao.IClienteDao;

import org.junit.Assert;
import org.junit.Test;

import java.sql.SQLException;
import java.util.List;
import java.util.Objects;


public class ClienteTest {

    @Test
    public void cadastrarTest() throws SQLException {
        IClienteDao clienteDao = new ClienteDao();

        Cliente cliente = new Cliente();
        cliente.setCodigo("01");
        cliente.setNome("test");

        int qtd = clienteDao.cadastrar(cliente);
        Assert.assertEquals(1, qtd);

        Cliente clienteDb = clienteDao.consultar(cliente.getCodigo());
        Assert.assertNotNull(clienteDb);
        Assert.assertNotNull(clienteDb.getId());
        Assert.assertEquals(cliente.getNome(), clienteDb.getNome());
        Assert.assertEquals(cliente.getCodigo(), clienteDb.getCodigo());

        int qtdDel = clienteDao.excluir(clienteDb);

        Assert.assertEquals(1, qtdDel);
    }

    @Test
    public void atualizarClienteTest() throws SQLException {
        IClienteDao clienteDao = new ClienteDao();

        Cliente cliente = new Cliente();
        cliente.setCodigo("01");
        cliente.setNome("test");

        int qtd = clienteDao.cadastrar(cliente);
        Assert.assertEquals(1, qtd);




        Cliente clienteDb = clienteDao.consultar(cliente.getCodigo());
        Assert.assertNotNull(clienteDb);
        Assert.assertNotNull(clienteDb.getId());
        Assert.assertEquals(cliente.getNome(), clienteDb.getNome());
        Assert.assertEquals(cliente.getCodigo(), clienteDb.getCodigo());

        cliente.setNome("sei la");

        int qtdUpt = clienteDao.atualizar(clienteDb,cliente);

        Assert.assertEquals(1, qtdUpt);

        int qtdDel = clienteDao.excluir(clienteDb);

        Assert.assertEquals(1, qtdDel);
    }

    @Test
    public void BuscarTodosTest() throws SQLException {
        IClienteDao clienteDao = new ClienteDao();

        Cliente cliente = new Cliente();
        cliente.setCodigo("01");
        cliente.setNome("test");

        Cliente cliente1 = new Cliente();
        cliente1.setCodigo("02");
        cliente1.setNome("test1");

        int qtd = clienteDao.cadastrar(cliente);
        Assert.assertEquals(1, qtd);

        qtd = clienteDao.cadastrar(cliente1);
        Assert.assertEquals(1, qtd);



        List<Cliente> clientes =  clienteDao.buscarTodos();
        for (Cliente clienteDb : clientes) {
            Assert.assertNotNull(clienteDb);
            Assert.assertNotNull(clienteDb.getId());
            if (Objects.equals(cliente.getNome(), clienteDb.getNome())) {
                Assert.assertEquals(cliente.getNome(), clienteDb.getNome());
                Assert.assertEquals(cliente.getCodigo(), clienteDb.getCodigo());
            }else {
                Assert.assertEquals(cliente1.getNome(), clienteDb.getNome());
                Assert.assertEquals(cliente1.getCodigo(), clienteDb.getCodigo());
            }
            try {
                clienteDao.excluir(clienteDb);
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }


        }

    }
}
