package com.manyevents.api.domain.coupon;
import com.manyevents.api.domain.event.Event;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


import java.util.Date;
import java.util.UUID;

@Entity
@Table(name = "CUPOM")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Coupon {

    @Id
    @GeneratedValue
    private UUID id;

    private Integer desconto;

    private Date validade;

    @ManyToOne
    @JoinColumn(name = "evento_id")
    private Event event;
}
