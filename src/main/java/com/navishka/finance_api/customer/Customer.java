package com.navishka.finance_api.customer;

import com.navishka.finance_api.common.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;


@Entity
@Table
@SQLDelete(sql = "UPDATE customer SET deleted = true, version = version + 1 WHERE id = ? AND version = ?")
@SQLRestriction("deleted = false")
@Getter
@Setter
public class Customer extends BaseEntity {

    // Customer's ID in the bank or product system
    @Column(length = 100)
    private String externalCustomerId;

    @Column(nullable = false)
    private String name;

    @Column(length = 30, nullable = false)
    private String contactNumber;

    @Column(nullable = false)
    private String email;

    @Column(length = 500)
    private String address;

    @Column(length = 50)
    private String taxNumber;

    @Column(length = 500)
    private String billingAddress;

    @Column(nullable = false, columnDefinition = "false")
    private Boolean deleted;

    @Column(nullable = false, columnDefinition = "true")
    private Boolean active;

}
