package xyz.seunghwanly.spring_practice.repository

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.Test
import xyz.seunghwanly.spring_practice.domain.Member

class MemoryMemberRepositoryTest {
    val memberRepository = MemoryMemberRepository()

    @AfterEach
    fun cleanUp() {
        memberRepository.clear()
    }

    @Test
    fun save(): Unit {
        val newMemberName = "James"
        memberRepository.save(newMemberName)

        val result = memberRepository.findByName(newMemberName)
        Assertions.assertNotNull(result)
        Assertions.assertEquals("James", result?.name)
    }

    @Test
    fun findByName(): Unit {
        memberRepository.save("James")
        memberRepository.save("Chris")

        val result = memberRepository.findByName("Chris")
        Assertions.assertNotNull(result)
    }


    @Test
    fun findAll(): Unit {
        memberRepository.save("James")
        memberRepository.save("Chris")

        val result = memberRepository.findAll()
        assertThat(result).hasSize(2)
    }
}