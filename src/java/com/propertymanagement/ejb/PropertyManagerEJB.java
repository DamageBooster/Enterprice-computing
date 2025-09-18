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
public class PropertyManagerEJB {
     //Attributes             
    @PersistenceContext(unitName = "PMSDBPU")
    private EntityManager em;

    //Public methods           
    public List<PropertyManager> findManager() {
        Query query = em.createNamedQuery("findAllManager");
        return query.getResultList();
    }

    public PropertyManager createManager(PropertyManager Manager) {
        em.persist(Manager);
        return Manager;
    }
    
    public List<PropertyManager> searchManagerByName(String firstname, String lastname) {
        return em.createNamedQuery("PropertyManager.findByName", PropertyManager.class)
                            .setParameter("firstName", "%" + firstname.toLowerCase() + "%")
                            .setParameter("lastName", "%" + lastname.toLowerCase() + "%")
                            .getResultList();
    }
    
    public void allocateProperty(Long managerId, Long propertyId) {
        PropertyManager manager = em.find(PropertyManager.class, managerId);
        Property property = em.find(Property.class, propertyId);
        
        Allocation allocation = new Allocation();
        allocation.setProperty(property);
        allocation.setCreation(new Date());
        
        manager.addAllocation(allocation);
        em.merge(manager);
    }
    
}
