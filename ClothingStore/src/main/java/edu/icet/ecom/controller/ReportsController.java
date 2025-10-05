package edu.icet.ecom.controller;

import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.view.JasperViewer;

import java.io.File;
import java.sql.Connection;
import java.sql.DriverManager;

public class ReportsController {

    public void generateProductReport() {
        try {

            Connection connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/clothify_store", "root", "1234");


            String reportPath = "src/main/resources/reports/products_report.jrxml";
            JasperReport jasperReport = JasperCompileManager.compileReport(reportPath);


            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, null, connection);


            String outputPath = "src/main/resources/reports/products_report.pdf";
            JasperExportManager.exportReportToPdfFile(jasperPrint, outputPath);


            JasperViewer.viewReport(jasperPrint, false);

            System.out.println("Report generated successfully at: " + new File(outputPath).getAbsolutePath());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
