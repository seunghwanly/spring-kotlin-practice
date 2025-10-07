package xyz.seunghwanly.spring_practice.repository

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import xyz.seunghwanly.spring_practice.domain.Member

@Repository
interface SpringDataJpaMemberRepository : JpaRepository<Member, Long>, MemberRepository {
}