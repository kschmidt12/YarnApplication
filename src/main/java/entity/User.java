package entity;


import org.hibernate.annotations.GenericGenerator;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a registered user of the Yarn Stash application.
 * Each user can own multiple yarn entries and crochet projects.
 *
 * @author Katie Schmidt
 */
@Entity
@Table(name = "user")

public class User {
    @Id
    @GeneratedValue(strategy= GenerationType.AUTO, generator="native")
    @GenericGenerator(name = "native",strategy = "native")
    private int id;

    @Column(name = "name")
    private String name;

    @Column(name = "email")
    private String email;

    @Column(name = "username")
    private String userName;


    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Yarn> yarnList = new ArrayList<>();

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Project> projectList = new ArrayList<>();

    /**
     * Instantiates a new User.
     */
    public User() {
    }

    /**
     * Instantiates a new User.
     *
     * @param name     the  name
     * @param email    the email
     * @param userName the username
     * @param id       the id
     */
    public User(int id, String name, String email, String userName) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.userName = userName;
    }

    /**
     * Adds yarn to the user's inventory and establishes ownership.
     *
     * @param yarn the yarn to add
     */
    public void addYarn(Yarn yarn) {
        yarnList.add(yarn);
        yarn.setUser(this);
    }

    /**
     * Removes yarn from the user's inventory.
     *
     * @param yarn the yarn to remove
     */
    public void removeYarn(Yarn yarn) {
        yarnList.remove(yarn);
        yarn.setUser(null);
    }

    /**
     * Gets the user's yarn inventory.
     *
     * @return the list of yarn owned by the user
     */
    public List<Yarn> getYarn() {
        return yarnList;
    }

    /**
     * Sets the user's yarn inventory.
     *
     * @param yarn the list of yarn owned by the user
     */
    public void setYarn(List<Yarn> yarn) {
        this.yarnList = yarn;
    }

    /**
     * Gets name.
     *
     * @return the name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets name.
     *
     * @param name the  name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets email.
     *
     * @return the email
     */
    public String getEmail() {
        return email;
    }

    /**
     * Sets email
     *
     * @param email the email
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Gets entity.user name.
     *
     * @return the entity.user name
     */
    public String getUserName() {
        return userName;
    }

    /**
     * Sets entity.user name.
     *
     * @param userName the entity.user name
     */
    public void setUserName(String userName) {
        this.userName = userName;
    }

    /**
     * Gets id.
     *
     * @return the id
     */
    public int getId() {
        return id;
    }

    /**
     * Sets id.
     *
     * @param id the id
     */
    public void setId(int id) {
        this.id = id;
    }


}