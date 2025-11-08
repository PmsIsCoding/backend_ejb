package org.cours.backendejb.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "image")
public class Image {
    @Id
    @Column(name = "idimage", nullable = false)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idarticle")
    private Article idarticle;

    @Column(name = "path", length = 254)
    private String path;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Article getIdarticle() {
        return idarticle;
    }

    public void setIdarticle(Article idarticle) {
        this.idarticle = idarticle;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

}