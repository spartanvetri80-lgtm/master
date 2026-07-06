package com.omrbranch.report;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import net.masterthought.cucumber.*;



public class Reporting {
	public static void genarateJvmReport(String jsonFile) {
		File file = new File("C:\\Users\\USER\\eclipse-workspace\\CucumberClass\\target");
		Configuration configuration = new  Configuration(file, "report");
		configuration.addClassifications("Browser", "chrome");
		configuration.addClassifications("FirstName", "Vetri");
		List<String> jsonFiles = new ArrayList<String>();
		jsonFiles.add(jsonFile);
		ReportBuilder builder = new ReportBuilder(jsonFiles, configuration);
		builder.generateReports();
}
}
