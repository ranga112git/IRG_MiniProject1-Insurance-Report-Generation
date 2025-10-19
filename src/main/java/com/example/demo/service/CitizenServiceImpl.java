package com.example.demo.service;

import java.io.File;
import java.io.FileOutputStream;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.sl.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.wp.usermodel.Paragraph;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;

import com.example.demo.binding.ServletRequest;
import com.example.demo.entity.CitizenPlan;
import com.example.demo.repo.CitizenRepo;
import com.example.demo.utility.EmailsUtility;
import com.example.demo.utility.ExcelGenerator;
import com.example.demo.utility.PdfGenerator;
import com.lowagie.text.Document;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.PageSize;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfTable;
import com.lowagie.text.pdf.PdfWriter;

import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;

@Service
public class CitizenServiceImpl implements CitizenService{
	@Autowired
	private CitizenRepo repo;
	@Autowired
	private ExcelGenerator excelgenerator;
	@Autowired
	private PdfGenerator pdfgenerator;
    @Autowired
	private EmailsUtility emailUtility;
	
	@Override
	public List<String> getPlanNames() {
		
		return repo.getPlanNames();
	}

	@Override
	public List<String> getPlanStatus() {
		return repo.getPlanStatus();
	}
	
	
	
	

@Override
	public boolean exportExcel(HttpServletResponse response)  throws Exception{
	
	File file=new File("Plans.xls");
	
	List<CitizenPlan>	plans=repo.findAll();
	excelgenerator.generate(response,plans,file);
	
	String subject="Test mail subject";
	String body="<h1>test mila body</h1>";
	String to="nanduranga112@gmail.com";
	
	emailUtility.sendEmail(subject, body, to,file);
	file.delete();
		return true;
	}

	@Override
	public boolean exportPdf(HttpServletResponse response) throws Exception {
		// TODO Auto-generated method stub
		File f=new File("Plans.pdf");
	List<CitizenPlan>	plans=repo.findAll();
	pdfgenerator.generate(response,plans,f);
	
	
	String subject="Test mail subject";
	String body="<h1>test mila body</h1>";
	String to="nanduranga112@gmail.com";
	
	emailUtility.sendEmail(subject, body, to, f);
	f.delete();
		return true;
	}

	@Override
	public List<CitizenPlan> search(ServletRequest request) {
		
		CitizenPlan entity=new CitizenPlan();
		if(null!=request.getPlanName() && !"".equals(request.getPlanName())) {
			entity.setPlanName(request.getPlanName());
		}
		if(null!=request.getPlanStatus() && !"".equals(request.getPlanStatus())) {
			entity.setPlanStatus(request.getPlanStatus());
		}
		if(null!=request.getGender() && !"".equals(request.getGender())) {
			entity.setGender(request.getGender());
		}
		
		if(null!=request.getStartDate() && !"".equals(request.getStartDate())) {
			String startDate=request.getStartDate();
			DateTimeFormatter  format=DateTimeFormatter.ofPattern("yyyy-MM-dd");
			LocalDate local=LocalDate.parse(startDate, format);
			entity.setPlanStartDate(local);
			
		}
		
		if(null!=request.getEndDate() && !"".equals(request.getEndDate())) {
			String startDate=request.getEndDate();
			DateTimeFormatter  format=DateTimeFormatter.ofPattern("yyyy-MM-dd");
			LocalDate local=LocalDate.parse(startDate, format);
			entity.setPlanEndDate(local);
			
		}
		
		return repo.findAll(Example.of(entity));
	}

}
