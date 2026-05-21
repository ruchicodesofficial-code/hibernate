package model;

import javax.persistence.*;

@Entity
public class Orders {
    @Id
    @GeneratedValue
    private int id;
    private String product;
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
    public Orders(){}

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getProduct() {
        return product;
    }

    public void setProduct(String product) {
        this.product = product;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

}
