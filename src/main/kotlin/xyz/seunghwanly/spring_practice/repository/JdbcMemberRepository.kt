package xyz.seunghwanly.spring_practice.repository

import org.springframework.jdbc.datasource.DataSourceUtils
import xyz.seunghwanly.spring_practice.domain.Member
import java.sql.Connection
import java.sql.ResultSet
import java.sql.SQLException
import java.sql.Statement
import javax.sql.DataSource

class JdbcMemberRepository(
    val source: DataSource
) : MemberRepository {

    private val dataSource: DataSource = source

    override fun save(name: String): Member {
        val query = "insert into member(name) values(?)"

        var connection: Connection? = null
        var statement: Statement? = null
        var resultSet: ResultSet? = null

        try {
            connection = getConnection()
            statement = connection.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)
            statement.setString(1, name)

            statement.executeUpdate()

            resultSet = statement.generatedKeys

            if (!resultSet.next()) {
                throw SQLException("Can't save result")
            }

            val id = resultSet.getLong(1)
            return Member(id, name)
        } catch (e: Exception) {
            throw IllegalStateException(e)
        } finally {
            close(connection, statement, resultSet)
        }
    }

    override fun save(member: Member): Member {
        throw NotImplementedError()
    }

    override fun findById(id: Long): Member? {
        val query = "select * from member where id=?"

        var connection: Connection? = null
        var statement: Statement? = null
        var resultSet: ResultSet? = null

        try {
            connection = getConnection()
            statement = connection.prepareStatement(query)
            statement.setLong(1, id)

            resultSet = statement.executeQuery()

            if (!resultSet.next()) {
                return null
            }

            val memberId = resultSet.getLong("id")
            val name = resultSet.getString("name")

            return Member(memberId, name)
        } catch (e: Exception) {
            throw IllegalStateException(e)
        } finally {
            close(connection, statement, resultSet)
        }
    }

    override fun findByName(name: String): Member? {
        val query = "select * from member where name=?"

        var connection: Connection? = null
        var statement: Statement? = null
        var resultSet: ResultSet? = null

        try {
            connection = getConnection()
            statement = connection.prepareStatement(query)
            statement.setString(1, name)

            resultSet = statement.executeQuery()

            if (!resultSet.next()) {
                return null
            }

            val id = resultSet.getLong("id")
            val memberName = resultSet.getString("name")
            return Member(id, memberName)
        } catch (e: Exception) {
            throw IllegalStateException(e)
        } finally {
            close(connection, statement, resultSet)
        }
    }

    override fun findAll(): List<Member> {
        val query = "select * from member"

        var connection: Connection? = null
        var statement: Statement? = null
        var resultSet: ResultSet? = null

        try {
            connection = getConnection()
            statement = connection.prepareStatement(query)
            resultSet = statement.executeQuery()

            val members = mutableListOf<Member>()

            while (resultSet.next()) {
                val id = resultSet.getLong("id")
                val name = resultSet.getString("name")
                members.add(Member(id, name))
            }

            return members.toList()
        } catch (e: Exception) {
            throw IllegalStateException(e)
        } finally {
            close(connection, statement, resultSet)
        }
    }


    private fun getConnection(): Connection {
        return DataSourceUtils.getConnection(dataSource)
    }


    /**
     * 역순으로 close
     */
    private fun close(connection: Connection?, statement: Statement?, resultSet: ResultSet?) {
        // ResultSet
        try {
            resultSet?.close()
        } catch (e: SQLException) {
            e.printStackTrace()
        }
        // Statement
        try {
            statement?.close()
        } catch (e: SQLException) {
            e.printStackTrace()
        }
        // Connection
        try {
            DataSourceUtils.releaseConnection(connection, dataSource)
        } catch (e: SQLException) {
            e.printStackTrace()
        }
    }

}