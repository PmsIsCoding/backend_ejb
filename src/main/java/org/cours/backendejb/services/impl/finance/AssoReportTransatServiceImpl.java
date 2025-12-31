package org.cours.backendejb.services.impl.finance;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.*;
import org.cours.backendejb.entities.finance.AssoReportTransat;
import org.cours.backendejb.services.interfaces.finance.AssoReportTransatService;
import java.util.List;

@Stateless
public class AssoReportTransatServiceImpl implements AssoReportTransatService {

    @PersistenceContext(unitName = "commercePU")
    private EntityManager em;

    @Override
    public AssoReportTransat create(AssoReportTransat assoReportTransat) {
        em.persist(assoReportTransat);
        em.flush();
        return assoReportTransat;
    }

    @Override
    public AssoReportTransat update(AssoReportTransat assoReportTransat) {
        return em.merge(assoReportTransat);
    }

    @Override
    public void delete(Long idRapportFinancier, Long idTransaction) {
        AssoReportTransat asso = findById(idRapportFinancier, idTransaction);
        if (asso != null) em.remove(asso);
    }

    @Override
    public AssoReportTransat findById(Long idRapportFinancier, Long idTransaction) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<AssoReportTransat> cq = cb.createQuery(AssoReportTransat.class);
        Root<AssoReportTransat> root = cq.from(AssoReportTransat.class);
        cq.where(
            cb.and(
                cb.equal(root.get("id").get("idrapportfinancier"), idRapportFinancier),
                cb.equal(root.get("id").get("idtransaction"), idTransaction)
            )
        );
        List<AssoReportTransat> results = em.createQuery(cq).getResultList();
        return results.isEmpty() ? null : results.get(0);
    }

    @Override
    public List<AssoReportTransat> findAll() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<AssoReportTransat> cq = cb.createQuery(AssoReportTransat.class);
        Root<AssoReportTransat> root = cq.from(AssoReportTransat.class);
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<AssoReportTransat> findByRapport(Long idRapportFinancier) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<AssoReportTransat> cq = cb.createQuery(AssoReportTransat.class);
        Root<AssoReportTransat> root = cq.from(AssoReportTransat.class);
        cq.where(cb.equal(root.get("rapportFinancier").get("id"), idRapportFinancier));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<AssoReportTransat> findByTransaction(Long idTransaction) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<AssoReportTransat> cq = cb.createQuery(AssoReportTransat.class);
        Root<AssoReportTransat> root = cq.from(AssoReportTransat.class);
        cq.where(cb.equal(root.get("transaction").get("id"), idTransaction));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<AssoReportTransat> findPaginated(int page, int size) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<AssoReportTransat> cq = cb.createQuery(AssoReportTransat.class);
        Root<AssoReportTransat> root = cq.from(AssoReportTransat.class);
        return em.createQuery(cq).setFirstResult(page * size).setMaxResults(size).getResultList();
    }

    @Override
    public long count() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Long> cq = cb.createQuery(Long.class);
        Root<AssoReportTransat> root = cq.from(AssoReportTransat.class);
        cq.select(cb.count(root));
        return em.createQuery(cq).getSingleResult();
    }
}
