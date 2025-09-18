package com.propertymanagement.ejb;

import com.propertymanagement.entities.Allocation;
import com.propertymanagement.entities.Property;
import com.propertymanagement.entities.PropertyManager;
import jakarta.ejb.Stateless;
import jakarta.ejb.LocalBean;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import java.util.Date;
import java.util.List;


/**
 *
 * @author Sagar
 */
@Stateless
@LocalBean
public class AllocationEJB {
    //Attributes             
    @PersistenceContext(unitName = "PMSDBPU")
    private EntityManager em;

    //Public methods           
    public List<Allocation> findAllocations() {
        Query query = em.createNamedQuery("findAllAllocations");
        return query.getResultList();
    }

    public void createLot(Long propertyId, Long managerId) {
        Property property = em.find(Property.class, propertyId);
        PropertyManager manager = em.find(PropertyManager.class, managerId);
        if (property != null && manager != null) {
            Allocation allocation = new Allocation();
            allocation.setProperty(property);
            allocation.setCreation(new Date());
            
            manager.addAllocation(allocation);
            em.merge(manager);
        }
    }
    
    public Allocation searchAllocationById(Long id) {
        return em.createNamedQuery("Allocation.findById", Allocation.class)
             .setParameter("id", id)
             .getSingleResult();
    }
    
     public void deleteAllocation(Long id) {
        Allocation allocation = searchAllocationById(id);
        if (allocation != null) {
            PropertyManager manager = em.createQuery(
                "SELECT pm FROM PropertyManager pm JOIN pm.allocations a WHERE a.id = :allocationId", 
                PropertyManager.class)
                .setParameter("allocationId", id)
                .getSingleResult();
            manager.removeAllocation(allocation);
            em.merge(manager);
        }
    }
}
