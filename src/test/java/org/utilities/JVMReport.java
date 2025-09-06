package org.utilities;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import net.masterthought.cucumber.Configuration;
import net.masterthought.cucumber.ReportBuilder;

public class JVMReport {
	
public static void generateJVMReport(String Jsonpath) {
	
	// 1.Path of The Report Folder
	File f = new File(System.getProperty("user.dir")+"\\All Reports\\JVM Report");
	
	// 2.Adding Some More Details in The Report
	Configuration con = new Configuration(f, "Amazon Application");
	con.addClassifications("Java", "jdk 1.8");
	con.addClassifications("Browser", "Chrome");
	con.addClassifications("Browser Version", "Version 132.0.6834.196");
	con.addClassifications("OS", "Windows");
	con.addClassifications("Windows Version", "Windows 10");
	con.addClassifications("Framework Name", "Cucumber");
	
	// 3.Adding Json Path into The List
	List<String> li = new ArrayList<String>();
	li.add(Jsonpath);
	
	// 4.Generating Report
	ReportBuilder r = new ReportBuilder(li, con);
	r.generateReports();

}
}
