package xyz.seunghwanly.spring_practice.repository

import xyz.seunghwanly.spring_practice.domain.Member

interface MemberRepository {

    fun save(name: String): Member

    fun save(member: Member): Member

    fun findById(id: Long): Member?

    fun findByName(name: String): Member?

    fun findAll(): List<Member>
}