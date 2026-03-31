package org.example.service;
import org.example.model.Produto;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
@Service
public class ProdutoService {

    private final List<Produto> produtos = new ArrayList<>();

    public ProdutoService(){
        produtos.add(new Produto(1L, "Caixa de Ovo", "C/30 ovos", "R$99,99", "50"));
        produtos.add(new Produto(2L, "Bom Bom Lacta", "C/10 chocolates","R$154,00", "10" ));
        produtos.add(new Produto(3L, "Goiabada", "Predilecta", "R$200,00", "5"));
    }

    public List<Produto> listarTodos(){
        return produtos;
    }

    public Produto adicionar(Produto produto){
        Long novoCodigo = (long) (produtos.size() + 1);
        produto.setCodigo(novoCodigo);
        produtos.add(produto);
        return produto;
    }
}
