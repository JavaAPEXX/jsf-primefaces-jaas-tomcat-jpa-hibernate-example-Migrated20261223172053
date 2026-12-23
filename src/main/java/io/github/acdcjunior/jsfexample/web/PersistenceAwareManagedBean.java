package io.github.acdcjunior.jsfexample.web;

import java.io.Serializable;
import jakarta.faces.annotation.ManagedProperty;
import jakarta.inject.Inject;
import io.github.acdcjunior.jsfexample.domain.Company;

import jakarta.inject.Named;
import jakarta.enterprise.context.SessionScoped;
import jakarta.persistence.EntityManager;
import java.util.List;

@Named
@SessionScoped
public class PersistenceAwareManagedBean implements Serializable {

    @Inject
    @ManagedProperty("#{entityManagerFactoryBean.entityManager}")
    private EntityManager entityManager;

    public void setEntityManager(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    public List<Company> getAllCompanies() {
        System.out.println("MY ENTITY MANAGER IS: "+entityManager);
        return entityManager.createQuery("select c FROM Company c").getResultList();
    }

}