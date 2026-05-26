package br.com.lsantos.app;

import br.com.lsantos.dao.CarroDao;
import br.com.lsantos.domain.*;

import java.util.Arrays;

public class App {

    public static void main(String[] args) {

        Marca marca = new Marca("Chevrolet");

        Acessorio ar = new Acessorio("Ar condicionado");
        Acessorio multimidia = new Acessorio("Central multimidia");

        Documento doc = new Documento("ABC1234", "999999999");

        Carro carro = new Carro("Astra", 1995, marca);
        carro.setAcessorios(Arrays.asList(ar, multimidia));
        carro.setDocumento(doc);

        CarroDao dao = new CarroDao();
        dao.cadastrar(carro);

        System.out.println("Carro salvo!");
        System.out.println(dao.buscarTodos().size());
    }
}
