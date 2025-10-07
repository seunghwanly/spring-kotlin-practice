package xyz.seunghwanly.spring_practice.repository

import jakarta.persistence.EntityManager
import jakarta.persistence.PersistenceContext
import org.springframework.stereotype.Repository
import xyz.seunghwanly.spring_practice.domain.Member

open class JpaMemberRepository(
    entityManager: EntityManager
) : MemberRepository {

    @PersistenceContext
    private val em: EntityManager = entityManager

    override fun save(name: String): Member {
        val member = Member(name)
        em.persist(member)
        return member
    }

    override fun save(member: Member): Member {
        throw NotImplementedError()
    }

    override fun findById(id: Long): Member? {
        return em.find(Member::class.java, id)
    }

    /**
     * PK 기반이 아닌 Column으로 쿼리하는 경우에는
     * SQL를 꼭 작성해 줘야함!
     */
    override fun findByName(name: String): Member? {
        return em
            .createQuery("select m from Member as m where m.name = :name", Member::class.java)
            .setParameter("name", name)
            .resultList
            .firstOrNull()
    }

    override fun findAll(): List<Member> {
        return em.createQuery("select m from Member as m", Member::class.java).resultList
    }
}