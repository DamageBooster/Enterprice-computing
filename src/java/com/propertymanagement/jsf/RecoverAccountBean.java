package com.propertymanagement.jsf;

import com.propertymanagement.ejb.UserEJB;
import com.propertymanagement.entities.User;
import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;



/**
 *
 * @author Sagar
 */
@Named(value = "recoverAccount")
@RequestScoped
public class RecoverAccountBean {
    private String vCode;
    private User user = new User();
    private UserEJB userEJB;
    private String newPassword;
    private String vPassword;
    
    /**
     * Creates a new instance of RecoverAccountBean
     */
    public RecoverAccountBean() {
    }
    
    public void init(){
        User fetchedUser = userEJB.findUserByEmail((String) FacesContext.getCurrentInstance()
                            .getExternalContext().getSessionMap().get("emailAddress"));
        if (fetchedUser != null) {
            this.user = fetchedUser;
        }
    }
    
    public String recoverAccount() {
        if (newPassword.equals(vPassword)) {
            // Update password logic here
            user.setPassword(newPassword);
            userEJB.updateUser(user); 
            return "index.xhtml";
        } else {
            FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", "Passwords do not match."));
            return null; // Stay on the same page
        }
    }

    public String getVcode() {
        return vCode;
    }

    public void setVcode(String vCode) {
        this.vCode = vCode;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public String getNewPassword() {
        return newPassword;
    }

    public void setNewPassword(String newPassword) {
        this.newPassword = newPassword;
    }

    public String getVpassword() {
        return vPassword;
    }

    public void setVpassword(String vPassword) {
        this.vPassword = vPassword;
    }
}
