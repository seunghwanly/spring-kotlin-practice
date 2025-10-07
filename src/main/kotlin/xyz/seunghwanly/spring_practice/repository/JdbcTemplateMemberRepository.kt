//package xyz.seunghwanly.spring_practice.repository
//
//import org.springframework.jdbc.core.JdbcTemplate
//import org.springframework.jdbc.core.RowMapper
//import org.springframework.jdbc.core.namedparam.MapSqlParameterSource
//import org.springframework.jdbc.core.simple.SimpleJdbcInsert
//import xyz.seunghwanly.spring_practice.domain.Member
//import java.sql.ResultSet
//import javax.sql.DataSource
//
//class JdbcTemplateMemberRepository(
//    dataSource: DataSource,
//) : MemberRepository {
//
//    private val jdbcTemplate: JdbcTemplate = JdbcTemplate(dataSource)
//
//    override fun save(name: String): Member {
//        val jdbcInsert = SimpleJdbcInsert(jdbcTemplate)
//        jdbcInsert.withTableName("member").usingGeneratedKeyColumns("id")
//
//        val parameters = hashMapOf<String, String>()
//        parameters["name"] = name
//
//        val key = jdbcInsert.executeAndReturnKey(MapSqlParameterSource(parameters))
//
//        return Member(key.toLong(), name)
//    }
//
//    override fun findById(id: Long): Member? {
//        val sql = "select * from member where id = ?"
//        val result = jdbcTemplate.query(sql, MemberRowMapper(), id)
//        return result.firstOrNull()
//    }
//
//    override fun findByName(name: String): Member? {
//        val sql = "select * from member where name = ?"
//        val result = jdbcTemplate.query(sql, MemberRowMapper(), name)
//        return result.firstOrNull()
//    }
//
//    override fun findAll(): List<Member> {
//        val sql = "select * from member"
//        val result = jdbcTemplate.query(sql, MemberRowMapper())
//        return result
//    }
//}
//
//private class MemberRowMapper : RowMapper<Member> {
//    override fun mapRow(rs: ResultSet, rowNum: Int): Member {
//        val id = rs.getLong("id")
//        val name = rs.getString("name")
//
//        return Member(id, name)
//    }
//}