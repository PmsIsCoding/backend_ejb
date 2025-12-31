package org.cours.backendejb.services.impl.finance;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.*;
import org.cours.backendejb.entities.finance.RapportFinancier;
import org.cours.backendejb.services.interfaces.finance.RapportFinancierService;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Stateless
public class RapportFinancierServiceImpl implements RapportFinancierService {

    @PersistenceContext(unitName = "commercePU")
    private EntityManager em;

    @Override
    public RapportFinancier create(RapportFinancier rapportFinancier) {
        em.persist(rapportFinancier);
        em.flush();
        return rapportFinancier;
    }

    @Override
    public RapportFinancier update(RapportFinancier rapportFinancier) {
        return em.merge(rapportFinancier);
    }

    @Override
    public void delete(Long id) {
        RapportFinancier rapportFinancier = findById(id);
        if (rapportFinancier != null) em.remove(rapportFinancier);
    }

    @Override
    public RapportFinancier findById(Long id) {
        return em.find(RapportFinancier.class, id);
    }

    @Override
    public List<RapportFinancier> findAll() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<RapportFinancier> cq = cb.createQuery(RapportFinancier.class);
        Root<RapportFinancier> root = cq.from(RapportFinancier.class);
        cq.orderBy(cb.desc(root.get("datedebut")));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<RapportFinancier> findByDateRange(LocalDate start, LocalDate end) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<RapportFinancier> cq = cb.createQuery(RapportFinancier.class);
        Root<RapportFinancier> root = cq.from(RapportFinancier.class);
        List<Predicate> predicates = new ArrayList<>();
        if (start != null) {
            predicates.add(cb.greaterThanOrEqualTo(root.get("dateDebut"), start));
        }
        if (end != null) {
            predicates.add(cb.lessThanOrEqualTo(root.get("dateFin"), end));
        }
        if (!predicates.isEmpty()) {
            cq.where(predicates.toArray(new Predicate[0]));
        }
        cq.orderBy(cb.desc(root.get("datedebut")));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<RapportFinancier> findByBoutique(Long idBoutique) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<RapportFinancier> cq = cb.createQuery(RapportFinancier.class);
        Root<RapportFinancier> root = cq.from(RapportFinancier.class);
        cq.where(cb.equal(root.get("boutique").get("id"), idBoutique));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<RapportFinancier> findByType(String type) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<RapportFinancier> cq = cb.createQuery(RapportFinancier.class);
        Root<RapportFinancier> root = cq.from(RapportFinancier.class);
        cq.where(cb.equal(root.get("type"), type));
        return em.createQuery(cq).getResultList();
    }

    @Override
    public List<RapportFinancier> findRecent(int limit) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<RapportFinancier> cq = cb.createQuery(RapportFinancier.class);
        Root<RapportFinancier> root = cq.from(RapportFinancier.class);
        cq.orderBy(cb.desc(root.get("datedebut")));
        return em.createQuery(cq).setMaxResults(limit).getResultList();
    }

    @Override
    public RapportFinancier genererRapportJournalier(LocalDate date, Long idBoutique) {
        // TODO: Implémenter la génération du rapport journalier
        return null;
    }

    @Override
    public RapportFinancier genererRapportMensuel(int mois, int annee, Long idBoutique) {
        // TODO: Implémenter la génération du rapport mensuel
        return null;
    }

    @Override
    public RapportFinancier genererRapportAnnuel(int annee, Long idBoutique) {
        // TODO: Implémenter la génération du rapport annuel
        return null;
    }

    @Override
    public List<RapportFinancier> findPaginated(int page, int size) {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<RapportFinancier> cq = cb.createQuery(RapportFinancier.class);
        Root<RapportFinancier> root = cq.from(RapportFinancier.class);
        cq.orderBy(cb.desc(root.get("datedebut")));
        return em.createQuery(cq).setFirstResult(page * size).setMaxResults(size).getResultList();
    }

    @Override
    public long count() {
        CriteriaBuilder cb = em.getCriteriaBuilder();
        CriteriaQuery<Long> cq = cb.createQuery(Long.class);
        Root<RapportFinancier> root = cq.from(RapportFinancier.class);
        cq.select(cb.count(root));
        return em.createQuery(cq).getSingleResult();
    }
}
