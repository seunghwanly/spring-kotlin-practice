package xyz.seunghwanly.spring_practice.service

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import xyz.seunghwanly.spring_practice.repository.MemoryMemberRepository
import kotlin.test.BeforeTest

class MemberServiceTest {

    lateinit var memberRepository: MemoryMemberRepository
    lateinit var memberService: MemberService

    @BeforeTest
    fun setUp() {
        memberRepository = MemoryMemberRepository()
        memberService = MemberService(memberRepository)
    }

    @AfterEach
    fun cleanup() {
        memberRepository.clear()
    }

    @Test
    fun join() {
        val newMemberName = "Potter"

        val newMemberId = memberService.join(newMemberName)

        assertEquals("Potter", memberService.findById(newMemberId)?.name)
    }

    @Test
    fun joinDuplicateMember() {
        val newMemberName = "Potter"
        val duplicateMemberName = "Potter"

        memberService.join(newMemberName)

        val exception = assertThrowsExactly(IllegalStateException::class.java) {
            memberService.join(duplicateMemberName)
        }
        assertThat(exception).hasMessage("Member already exists")
    }

    @Test
    fun findMembers() {
        val newMemberName = "Harry"

        memberService.join(newMemberName)

        val result = memberService.findMembers()
        assertThat(result).hasSize(1)
    }

    @Test
    fun findMembersButEmpty() {
        val result = memberService.findMembers()
        assertThat(result).isEmpty()
    }

    @Test
    fun findById() {
        val member1Name = "Potter"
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