package xyz.seunghwanly.spring_practice.controller

import com.fasterxml.jackson.databind.util.ClassUtil.name
import org.springframework.stereotype.Controller
import org.springframework.ui.Model
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.ResponseBody

@Controller
 class HelloController {

    @GetMapping("hello")
     fun hello(model: Model): String {
        model.addAttribute("data", "Hello, World!")
        return "hello" // 'viewResolver' 가 찾을 viewName
    }

    @GetMapping("hello-mvc")
    fun helloMVC(@RequestParam("name", defaultValue = "Hommie") name: String, model: Model): String {
        model.addAttribute("name", name)
        return "hello-template"
    }

    @GetMapping("hello-string")
    @ResponseBody
    fun helloString(@RequestParam("name") name: String) : String {

        return "hello " + name
    }

    @GetMapping("hello-api")
    @ResponseBody
    fun helloAPI(@RequestParam("name") name: String): Hello {
        val hello = Hello()
        hello.name = name
        return hello
    }
}


class Hello(var name: String =  "Hommie") {
    public fun name(name: String) {
        this.name = name
    }





}