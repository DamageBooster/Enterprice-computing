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
@Named(value = "register")
@RequestScoped
public class Registration {
    private String vCode;
    private UserEJB userEJB;
    private String vPassword;

    private User user = new User();
    private List<User> userList = new ArrayList<User>();

    /**
     * Creates a new instance of Registration
     */
    public Registration() {
    }

    public String createAccount(){
        if (user.getPassword().equals(vPassword)) {
            user = userEJB.createUser(user);
            return "Success";
        } else {
            FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", "Passwords do not match."));
            System.out.println("Passwords do not match.");
            return "Failure";
        }
    }

    //Getters & Setters         
    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public List<User> getUserList() {
        return userList;
    }

    public void setUserList(List<User> userList) {
        this.userList = userList;
    }

    public String getVcode() {
        return vCode;
    }

    public void setVcode(String vCode) {
        this.vCode = vCode;
    }

    public String getVpassword() {
        return vPassword;
    }

    public void setVpassword(String vPassword) {
        this.vPassword = vPassword;
    }

}
