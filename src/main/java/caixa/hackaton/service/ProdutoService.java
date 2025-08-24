package caixa.hackaton.service;

import caixa.hackaton.model.dbHack.Produto;
import caixa.hackaton.repository.ProdutoDAO;
import jakarta.enterprise.context.ApplicationScoped;

import jakarta.transaction.Transactional;

import java.util.List;

@ApplicationScoped
@Transactional
public class ProdutoService {

    private ProdutoDAO produtoDAO;

    public ProdutoService( ProdutoDAO produtoDAO){
        this.produtoDAO = produtoDAO;
    }

//    @Transactional
    public List<Produto> listAll(){
        List<Produto> produtos = produtoDAO.findAll().list();
//                .page(Page.of(page, size))
//                .list();

        return produtos;

    }
}
