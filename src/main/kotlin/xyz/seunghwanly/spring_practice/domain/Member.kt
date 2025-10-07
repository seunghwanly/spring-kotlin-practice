package xyz.seunghwanly.spring_practice.domain

import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id


@Entity
class Member() {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long = 0L

    var name: String = ""

    constructor(name: String) : this() {
        this.name = name
    }

    constructor(id: Long, name: String) : this() {
        this.id = id
        this.name = name
    }
}