package com.propertymanagement.ejb;

import com.propertymanagement.entities.User;
import jakarta.ejb.Stateless;
import jakarta.ejb.LocalBean;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import java.util.List;

/**
 *
 * @author Sagar
 */
@Stateless
@LocalBean
public class UserEJB {
    //Attributes             
    @PersistenceContext(unitName = "PMSDBPU")
    private EntityManager em;

    //Public methods           
    public List<User> findUser() {
        Query query = em.createNamedQuery("findAllUser");
        return query.getResultList();
    }
    
    public User createUser(User user) {
        em.persist(user);
        return user;
    }
    
    public User findUserName(String username){
        try{
            Query query = em.createNamedQuery("findUserName").setParameter("username", username);
            return (User) query.getSingleResult();
        }catch(NoResultException e){
            return null;
        }
        
    }
    
    public User findUserByEmail(String email){
         try {
            Query query = em.createNamedQuery("findUserByEmail").setParameter("email", email);
                     return (User)query.getSingleResult();
        } catch (NoResultException e) {
            return null;    
        }
    }
    
    public void updateUser(User user) {
        em.merge(user);
    }
    
}
