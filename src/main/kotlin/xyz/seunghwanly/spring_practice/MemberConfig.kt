//package xyz.seunghwanly.spring_practice
//
//import jakarta.persistence.EntityManager
//import jakarta.persistence.PersistenceContext
//import jakarta.transaction.Transactional
//import org.springframework.beans.factory.annotation.Autowired
//import org.springframework.context.annotation.Bean
//import org.springframework.context.annotation.Configuration
//import xyz.seunghwanly.spring_practice.domain.Member
//import xyz.seunghwanly.spring_practice.repository.JdbcMemberRepository
////import xyz.seunghwanly.spring_practice.repository.JdbcTemplateMemberRepository
//import xyz.seunghwanly.spring_practice.repository.JpaMemberRepository
//import xyz.seunghwanly.spring_practice.repository.MemberRepository
//import xyz.seunghwanly.spring_practice.service.MemberService
//import javax.sql.DataSource
//
//@Configuration
//class MemberConfig (
//    private val memberRepository: MemberRepository
//) {
//
////    @PersistenceContext
////    private lateinit var em: EntityManager
//
//    @Bean
//    @Transactional
//    fun memberService(): MemberService {
//        return MemberService(memberRepository)
//    }
//
////    @Bean
////    fun memberRepository(): MemberRepository {
////        return MemoryMemberRepository()
////        return JdbcMemberRepository(dataSource)
////        return JdbcTemplateMemberRepository(dataSource)
////        return JpaMemberRepository(em)
////    }
//}