package xyz.seunghwanly.spring_practice.repository

import org.springframework.stereotype.Repository
import xyz.seunghwanly.spring_practice.domain.Member


class MemoryMemberRepository : MemberRepository {

    companion object {
        val store = hashMapOf<Long, Member>()
        var sequence: Long = 0L
    }


    override fun save(name: String): Member {
        val id = ++sequence
        val newMember = Member(id, name)
        store[id] = newMember
        return newMember
    }

    override fun save(member: Member): Member {
        throw NotImplementedError()
    }

    override fun findById(id: Long): Member? {
        return store[id]
    }

    override fun findByName(name: String): Member? {
        return store.values.find { it.name == name }
    }

    override fun findAll(): List<Member> {
        return store.values.toList()
    }

    fun clear(): Unit {
        store.clear()
    }
}