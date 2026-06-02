package com.example.demo;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import jakarta.websocket.server.PathParam;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
@Controller
public class controller {
	@Autowired
	public LogRepo logrepo;
	
	
/////////////////以下为数据库实操
	//查询数据库里的日志
	@GetMapping("/dblogs")
	public String getDbLogs(Model model){
		List<Log> log=logrepo.findAll();
		model.addAttribute("DbList",log);
		return "showdb";
	}
//////////////////////////////////////	
	//传空参，为上传日志做准备
	@GetMapping("/log/add")
	public String addLogPage(Model model) {
	    // 传一个空的 Log 对象过去，让前端表单绑定
	    model.addAttribute("logForm", new Log()); 
	    return "addlog";
	}
	//接受数据上传日志
	@PostMapping("/log/save")
	public String saveLog(Log log) {
	    // 这里的 log 对象已经自动填好了前端输入的内容
	    System.out.println("收到日志：" + log.getContent());
	    
	    // 保存到数据库逻辑 (你的 MyBatis 或 JPA 代码)
	    logrepo.save(log);
	    
	    // 保存完后，重定向回列表页
	    return "redirect:/dblogs"; 	
	}
	//删除日志
	/*
	 * @GetMapping("/log/delete") //@equestParam对应
	 * //http://localhost:8080/user?id=101这种连接的获取参数
	 * 
	 * public String delelog(@RequestParam("id") int id){ 
	 * logrepo.deleteById(id);
	 * return "redirect:/dblogs"; }
	 */
	@PostMapping("/api/log/delete")
	@ResponseBody // 关键：返回字符串或 JSON，而不是页面
	public String deleteLogAjax(@RequestParam("id") int id) {
	    // 1. 调用 JPA 执行删除
	    logrepo.deleteById(id);
	    // 2. 返回操作结果给前端 JS
	    return "success"; 
	}
//////////////////////////////////////////////////////////
	//进入修改页面
	@GetMapping("/log/edit")
	public String editPage(@RequestParam("id") int id, Model model) {
	    
	    Log oldLog = logrepo.findById(id).orElse(null); 
	    // 把旧数据传给前端，键名一定要和表单绑定的 th:object 一致
	    model.addAttribute("logForm", oldLog);
	    return "edit_log";
	}

	//接收修改后的数据
	@PostMapping("/log/update")
	public String updateLog(Log log) {
	    logrepo.save(log); // 执行 SQL 更新
	    return "redirect:/dblogs"; // 改完跳回列表
	}
}
