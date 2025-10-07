package xyz.seunghwanly.spring_practice.aop

import org.aspectj.lang.ProceedingJoinPoint
import org.aspectj.lang.annotation.Around
import org.aspectj.lang.annotation.Aspect
import org.springframework.stereotype.Component

@Aspect
@Component
class TimeTraceAop  {

    @Around("execution(* xyz.seunghwanly.spring_practice..*(..))")
    fun execute(joinPoint: ProceedingJoinPoint) : Any? {
        val start = System.currentTimeMillis()

        try {
            return joinPoint.proceed()
        } finally {
            val end = System.currentTimeMillis()
            val timeMs = end - start
            println("Time to proceed: ${joinPoint.toString()} --> $timeMs ms")
        }
    }
}