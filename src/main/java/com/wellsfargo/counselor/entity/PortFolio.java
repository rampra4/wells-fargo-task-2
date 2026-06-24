package com.wellsfargo.counselor.entity;

import jakarta.persistence.*;

import java.util.Date;

@Entity
public class PortFolio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long portFolioId;

    @OneToOne
    @JoinColumn(name = "client_id", nullable = false, unique = true)
    private Client client;

    @Column(nullable = false)
    private Date createDate;

    public PortFolio() {
    }
    public PortFolio(Client client, Date createDate) {
        this.client = client;
        this.createDate = createDate;
    }

    public long getUserId() {
        return portFolioId;
    }

    public Client getClient() {
        return client;
    }

    public Date getCreateDate() {
        return createDate;
    }

    public void setClient(Client client) {
        this.client = client;
    }
    public void setCreateDate(Date createDate) {
        this.createDate = createDate;
    }

}
