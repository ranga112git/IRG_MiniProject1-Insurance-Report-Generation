package com.example.demo.service;

import java.util.List;

import com.example.demo.binding.ServletRequest;
import com.example.demo.entity.CitizenPlan;

import jakarta.servlet.http.HttpServletResponse;

public interface CitizenService {
	
	public List<String> getPlanNames();
	
	public List<String> getPlanStatus();
	
	public List<CitizenPlan> search(ServletRequest rerquest);
	
	public boolean exportExcel(HttpServletResponse response) throws Exception;
	public boolean exportPdf(HttpServletResponse response) throws Exception;
}
