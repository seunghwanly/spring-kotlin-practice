package xyz.seunghwanly.spring_practice.controller

import org.springframework.beans.factory.annotation.Autowired
import org.springframework.stereotype.Controller
import org.springframework.ui.Model
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import xyz.seunghwanly.spring_practice.service.MemberService
import xyz.seunghwanly.spring_practice.view.MemberForm

/**
 * ``` java
 * @Controller
 * public class MemberController {
 *     private final MemberService memberService;
 *
 *     @Autowired  // 명시적으로 작성
 *     public MemberController(MemberService memberService) {
 *         this.memberService = memberService;
 *     }
 * }
 * ```
 * 아래 Kotlin에서는 간략하게 변경됨
 *
 * ``` kotlin
 * @Controller
 *  class MemberController(
 *      private val memberService: MemberService,
 *  )
 *  // @Autowired 생략 가능!
 * ```
 */
@Controller
class MemberController(service: MemberService) {
    private val memberService: MemberService = service


    @GetMapping("/member/join")
    fun joinMember(): String {
        return "member/join"
    }

    @PostMapping("/member/join")
    fun create(form: MemberForm): String {
        memberService.join(form.name)
        return "redirect:/"
    }

    @GetMapping("/member/list")
    fun memberList(model: Model): String {
        val members = memberService.findMembers()
        model.addAttribute("members", members)
        return "member/list"
    }
}