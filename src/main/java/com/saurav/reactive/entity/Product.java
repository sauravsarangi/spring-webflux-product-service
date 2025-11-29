package com.saurav.reactive.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Transient;
import org.springframework.data.domain.Persistable;
import org.springframework.data.relational.core.mapping.Table;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Table("PRODUCT")
public class Product implements Persistable<String> {

    @Id
    private String id;
    private String name;
    private int qty;
    private double price;

    // This flag is NOT stored in the DB, only used by Spring Data to decide INSERT vs UPDATE
    @Transient
    private boolean isNew = false;

    // Persistable implementation

    @Override
    public String getId() {
        return this.id;
    }

    @Override
    @Transient
    public boolean isNew() {
        return this.isNew;
    }

    // Convenience methods to control new/existing state

    public Product markNew() {
        this.isNew = true;
        return this;
    }

    public Product markNotNew() {
        this.isNew = false;
        return this;
    }
}
