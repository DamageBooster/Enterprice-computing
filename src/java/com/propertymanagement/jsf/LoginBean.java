package com.propertymanagement.jsf;

import com.propertymanagement.ejb.UserEJB;
import com.propertymanagement.entities.User;
import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Sagar
 */
@Named(value = "login")
@RequestScoped
public class LoginBean {
    private UserEJB userEJB;
    private User user = new User();
    private List<User> userList = new ArrayList<User>();   
    /**
     * Creates a new instance of LoginBean
     */
    public LoginBean() {
        
    }
    
    public String authenticateUser(String username, String password){
        User userData = userEJB.findUserName(username);
        if(userData != null && userData.getPassword().equals(password)){
            FacesContext.getCurrentInstance().getExternalContext().getSessionMap().put("user", user);
            return "secured/dashboard.xhtml";
        }else{
            // Authentication failed
            FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_ERROR, "Login Failed", "Invalid username or password."));
            return null; 
        }
    }
    
    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
    
}
