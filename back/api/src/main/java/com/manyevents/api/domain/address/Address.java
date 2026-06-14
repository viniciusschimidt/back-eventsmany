package com.manyevents.api.domain.address;

import com.manyevents.api.domain.event.Event;
import jakarta.persistence.*;

import java.util.UUID;

@Table(name = "ENDERECO")
@Entity
public class Address {

    @Id
    @GeneratedValue
    private UUID  id;

    private String cidade;

    private String uf;

    @ManyToOne
    @JoinColumn(name = "evento_id")
    private Event event;

}
