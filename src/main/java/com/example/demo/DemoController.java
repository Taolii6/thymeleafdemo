package com.example.demo;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
@Controller
public class DemoController {
	@Autowired
	public LogRepo logrepo;
	
	//演示网页index
	@GetMapping("/hello")
    public String hello(Model model) {
        // 向模型中添加数据，键名为 "message"
        model.addAttribute("message", "你好，Thymeleaf！这是来自后端的数据。");
        // 返回字符串 "index"，对应 resources/templates/index.html
        return "index";
    }
	//演示网页，模拟一个user
	@GetMapping("/user")
	public String getUser(Model model) {
	    // 模拟一个用户对象
	    Map<String, Object> user = new HashMap<>();
	    user.put("name", "Ryoku");
	    user.put("age", 25);
	    user.put("role", "IT Developer");
	    
	    model.addAttribute("currentUser", user);
	    return "user_detail";
	}
	//演示网页，模拟数据库连接
	@GetMapping("/logs")
	public String getLogs(Model model) {
	    List<String> logs = Arrays.asList(
	        "2026-04-27 10:00:01 - 系统启动成功",
	        "2026-04-27 10:05:23 - 用户 Ryoku 登录",
	        "2026-04-27 10:10:45 - 数据库连接正常"
	    );
	    model.addAttribute("logList", logs);
	    return "logs";
	}
}
