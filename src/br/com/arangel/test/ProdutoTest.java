package br.com.arangel.test;

import br.com.arangel.main.dao.ClienteDao;
import br.com.arangel.main.dao.IClienteDao;
import br.com.arangel.main.dao.IProdutoDao;
import br.com.arangel.main.dao.ProdutoDao;
import br.com.arangel.main.domain.Cliente;
import br.com.arangel.main.domain.Produto;
import org.junit.Assert;
import org.junit.Test;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class ProdutoTest {

    @Test
    public void cadastrar() throws SQLException {
        IProdutoDao dao = new ProdutoDao();

        Produto produto = new Produto();
        produto.setNome("test");
        produto.setCodigo("01");
        produto.setPreco(35.25f);

        int qtd = dao.cadastrar(produto);

        Assert.assertEquals(1, qtd);

        int qtdDel = dao.excluir(produto);

        Assert.assertEquals(1, qtdDel);
    }

    @Test
    public void atualizarProdutoTest() throws SQLException {
        IProdutoDao dao = new ProdutoDao();

        Produto produto = new Produto();
        produto.setCodigo("01");
        produto.setNome("test");
        produto.setPreco(25.33f);

        int qtd = dao.cadastrar(produto);
        Assert.assertEquals(1, qtd);

        Produto produtoDb = dao.consultar(produto.getCodigo());
        Assert.assertNotNull(produtoDb);
        Assert.assertNotNull(produtoDb.getId());
        Assert.assertEquals(produto.getNome(), produtoDb.getNome());
        Assert.assertEquals(produto.getCodigo(), produtoDb.getCodigo());

        produto.setNome("sei la");

        int qtdUpt = dao.atualizar(produtoDb,produto);

        Assert.assertEquals(1, qtdUpt);

        int qtdDel = dao.excluir(produtoDb);

        Assert.assertEquals(1, qtdDel);
    }

    @Test
    public void buscarTodosTest() throws SQLException {
        IProdutoDao dao = new ProdutoDao();

        Produto produto = new Produto();
        produto.setNome("produto 1");
        produto.setPreco(20.5f);
        produto.setCodigo("05");

        int qtd = dao.cadastrar(produto);

        Assert.assertEquals(1, qtd);

        Produto produto1 = new Produto();
        produto1.setNome("Produto 2");
        produto1.setPreco(40.3f);
        produto1.setCodigo("20");

        qtd = dao.cadastrar(produto1);
        Assert.assertEquals(1, qtd);

        List<Produto> produtos = dao.buscarTodos();

        for(Produto produtoDb : produtos) {
            Assert.assertNotNull(produtoDb);
            Assert.assertNotNull(produtoDb.getId());

            if(Objects.equals(produtoDb.getNome(), produto.getNome())) {
                Assert.assertEquals(produto.getNome(), produtoDb.getNome());
                Assert.assertEquals(produto.getCodigo(), produtoDb.getCodigo());
            } else {
                Assert.assertEquals(produto1.getNome(), produtoDb.getNome());
                Assert.assertEquals(produto1.getCodigo(), produtoDb.getCodigo());
            }

            dao.excluir(produtoDb);
        }


    }
}
