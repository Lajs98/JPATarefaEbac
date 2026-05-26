package br.com.lsantos.dao;

import br.com.lsantos.domain.Carro;
import br.com.lsantos.util.JPAUtil;
import jakarta.persistence.EntityManager;
import java.util.List;

public class CarroDao implements ICarroDao {

    @Override
    public Carro cadastrar(Carro carro) {
        EntityManager em = JPAUtil.getEntityManager();
        em.getTransaction().begin();
        em.persist(carro);
        em.getTransaction().commit();
        em.close();
        return carro;
    }

    @Override
    public Carro buscar(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        Carro carro = em.find(Carro.class, id);
        em.close();
        return carro;
    }

    @Override
    public List<Carro> buscarTodos() {
        EntityManager em = JPAUtil.getEntityManager();
        List<Carro> lista =
                em.createNamedQuery("Carro.buscarTodos", Carro.class)
                  .getResultList();
        em.close();
        return lista;
    }

    @Override
    public Carro alterar(Carro carro) {
        EntityManager em = JPAUtil.getEntityManager();
        em.getTransaction().begin();
        carro = em.merge(carro);
        em.getTransaction().commit();
        em.close();
        return carro;
    }

    @Override
    public void excluir(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        em.getTransaction().begin();
        Carro carro = em.find(Carro.class, id);
        em.remove(carro);
        em.getTransaction().commit();
        em.close();
    }
}
