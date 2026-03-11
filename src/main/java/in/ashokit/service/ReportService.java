package in.ashokit.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.ashokit.dao.ReportDao;

@Service
public class ReportService {
	private ReportDao reportDao;
	
	

   @Autowired
public ReportService(ReportDao reportDao) {
	System.out.println("Param - Constructor");
	this.reportDao = reportDao;
}	


public void printName(Integer userId) {
	String nameById = reportDao.getNameById(userId);
	System.out.println(nameById);
}

	
}
