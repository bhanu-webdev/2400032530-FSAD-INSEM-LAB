package com.example.studentrestaurant;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "tables")
public class Table {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "table_number")
    private int tableNumber;

    @ManyToMany(cascade = CascadeType.ALL)
    @JoinTable(
        name = "table_dish",
        joinColumns = @JoinColumn(name = "table_id"),
        inverseJoinColumns = @JoinColumn(name = "dish_id")
    )
    private List<Dish> orders = new ArrayList<>();

    public Table() {}

    public Table(int tableNumber) {
        this.tableNumber = tableNumber;
    }

    public void addDish(Dish dish) {
        orders.add(dish);
    }

    @Override
    public String toString() {
        return "Table[Number=" + tableNumber + ", Orders=" + orders + "]";
    }
}