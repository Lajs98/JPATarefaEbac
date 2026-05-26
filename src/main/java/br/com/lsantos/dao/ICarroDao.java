package br.com.lsantos.dao;

import br.com.lsantos.domain.Carro;
import java.util.List;

public interface ICarroDao {

    Carro cadastrar(Carro carro);

    Carro buscar(Long id);

    List<Carro> buscarTodos();

    Carro alterar(Carro carro);

    void excluir(Long id);
}
