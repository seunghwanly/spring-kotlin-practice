package xyz.seunghwanly.spring_practice.service

import jakarta.persistence.EntityManager
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.transaction.annotation.Transactional

@SpringBootTest
@Transactional
class MemberServiceIntegrationTest {

    @Autowired
    private lateinit var memberService: MemberService

    @Test
    fun join() {
        val newMemberName = "새로운사람"
        val newMemberId = memberService.join(newMemberName)

        val foundMember = memberService.findById(newMemberId)

        assertEquals(newMemberName, foundMember?.name)
    }

    @Test
    fun joinDuplicateMember() {
        val newMemberName = "새로운사람2"
        val duplicateMemberName = "새로운사람2"

        memberService.join(newMemberName)

        val exception = assertThrowsExactly(IllegalStateException::class.java) {
            memberService.join(duplicateMemberName)
        }
        assertThat(exception).hasMessage("Member already exists")
    }

    @Test
    fun findMembers() {
        val previousMemberCount = memberService.findMembers().size

        val newMemberName = "Harry"

        memberService.join(newMemberName)

        val result = memberService.findMembers()
        assertThat(result).hasSize(1 + previousMemberCount)
    }

    @Test
    fun findMembersButEmpty() {
        val hasPreviousData = memberService.findMembers().isNotEmpty()

        val result = memberService.findMembers()
        if (hasPreviousData) {
            assertThat(result).isNotEmpty()
        } else {
            assertThat(result).isEmpty()
        }
    }

    @Test
    fun findById() {
        val member1Name = "Harry"
        val member2Name = "James"

        memberService.join(member1Name)
        memberService.join(member2Name)

        val registeredMembers = memberService.findMembers()
        val member1Id = registeredMembers.first { it.name == member1Name }.id

        val member1 = memberService.findById(member1Id)
        assertNotNull(member1)
        assertEquals(member1!!.id, member1Id)
    }
}