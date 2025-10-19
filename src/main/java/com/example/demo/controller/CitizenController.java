package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.binding.ServletRequest;
import com.example.demo.entity.CitizenPlan;
import com.example.demo.service.CitizenService;

import jakarta.servlet.http.HttpServletResponse;


@Controller
public class CitizenController {
     @Autowired
	private CitizenService service;
	
	@GetMapping("/")
	public String indexpage(Model model) {
		
		model.addAttribute("search", new ServletRequest());
		init(model);
		return "index";
	}
	
	@PostMapping("/searchdata")
	public String handleSearch(@ModelAttribute("search")  ServletRequest request,Model model){
		
 
		
		List<CitizenPlan> data= service.search(request);
		model.addAttribute("plans", data);
		
		init(model);
		
		return "index";     
		
		
	}
	
	private void init(Model model) {
		model.addAttribute("names", service.getPlanNames());
		model.addAttribute("status", service.getPlanStatus());
		
	}
	
	@GetMapping("/excel")
	public void excelExport(HttpServletResponse response,Model model) throws Exception {
		response.setContentType("application/octet-stream");
		response.addHeader("Content-Disposition", "attachment;filename=plans.xls");
	boolean status=	service.exportExcel(response);
	if(status) {
		model.addAttribute("msg", "Excel Report Sent to your email");
	}
	}
	
	
	
	@GetMapping("/pdf")
	public void pdfExport(HttpServletResponse response,Model model) throws Exception {
		response.setContentType("application/pdf");
		response.addHeader("Content-Disposition", "attachment;file=plans.pdf");
		boolean status=service.exportPdf(response);
		if(status) {
			model.addAttribute("msg", "excel report sent to your email");
		}
	}
	
	
	
	
	
	
}
