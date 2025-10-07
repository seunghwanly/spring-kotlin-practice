package xyz.seunghwanly.spring_practice.service

import jakarta.transaction.Transactional
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.stereotype.Service
import xyz.seunghwanly.spring_practice.domain.Member
import xyz.seunghwanly.spring_practice.repository.MemberRepository

@Service
class MemberService (
    private val memberRepository: MemberRepository
) {

    /**
     * 회원가입
     *
     * 같은 이름이 있는 경우 중복 회원으로 가입할 수 없음
     */
    fun join(name: String) : Long {
        validateDuplicateName(name)

        val newMember = Member(name)
        val saved = memberRepository.save(newMember)
        return saved.id
    }

    /**
     * 전체 회원 조회
     */
    fun findMembers(): List<Member> {
        return memberRepository.findAll()
    }

    /**
     * 특정 회원 조회
     */
    fun findById(id: Long): Member? {
        return memberRepository.findById(id)
    }

    private fun validateDuplicateName(name: String) {
        val result = memberRepository.findByName(name)
        if (result != null) {
            throw IllegalStateException("Member already exists")
        }
    }
}