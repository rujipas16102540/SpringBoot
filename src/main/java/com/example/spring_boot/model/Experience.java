package com.example.spring_boot.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

@Entity
@Table(name = "experiences")
public class Experience {
    @Id
    @Column(name = "id")
    private String id;

    @Column(name = "from_until")
    private String fromUntil;

    @Column(name = "position")
    private String position;

    @ManyToOne
    @JoinColumn(name = "user_id")
    @JsonBackReference
    private User user;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getFromUntil() {
        return fromUntil;
    }

    public void setFromUntil(String fromUntil) {
        this.fromUntil = fromUntil;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
