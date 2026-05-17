package com.adminpanel.listeners;

import com.adminpanel.config.ConfigReader;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import java.nio.file.Files;
import java.nio.file.Path;

public final class ExtentReportManager {
    private static ExtentReports extentReports;

    private ExtentReportManager() {
    }

    public static synchronized ExtentReports getReport() {
        if (extentReports == null) {
            try {
                Path reportDir = Path.of("test-output", "advanced-report");
                Files.createDirectories(reportDir);
                ExtentSparkReporter reporter = new ExtentSparkReporter(reportDir.resolve("AdminPanel-ExtentReport.html").toString());
                reporter.config().setDocumentTitle(ConfigReader.get("reportTitle"));
                reporter.config().setReportName(ConfigReader.get("reportName"));
                reporter.config().setTheme(Theme.DARK);
                reporter.config().setCss(customCss());
                reporter.config().setJs(customJs());

                extentReports = new ExtentReports();
                extentReports.attachReporter(reporter);
                extentReports.setSystemInfo("Framework", "Selenium Java POM");
                extentReports.setSystemInfo("Execution", "TestNG Parallel Methods");
                extentReports.setSystemInfo("Browser", ConfigReader.browser());
                extentReports.setSystemInfo("AUT", ConfigReader.baseUrl());
            } catch (Exception exception) {
                throw new IllegalStateException("Unable to initialize ExtentReports", exception);
            }
        }
        return extentReports;
    }

    public static synchronized void flush() {
        if (extentReports != null) {
            extentReports.flush();
        }
    }

    private static String customCss() {
        return """
                body { background: radial-gradient(circle at top left, #243b55 0, #111827 34%, #09090b 100%) !important; }
                .side-nav, .navbar, .test-wrapper { background: rgba(12,18,32,.92) !important; }
                .brand-logo { letter-spacing: 0 !important; }
                .card-panel, .test-content, .dashboard-view { border-radius: 8px !important; box-shadow: 0 18px 50px rgba(0,0,0,.28) !important; }
                .pass-bg { background: linear-gradient(135deg, #0f8b8d, #22c55e) !important; }
                .fail-bg { background: linear-gradient(135deg, #be123c, #f97316) !important; }
                .badge-primary { background: #38bdf8 !important; color: #07111f !important; }
                .test-name, .category-name, .author-name { letter-spacing: 0 !important; }
                """;
    }

    private static String customJs() {
        return """
                document.addEventListener('DOMContentLoaded', () => {
                  const title = document.querySelector('.brand-logo');
                  if (title) title.textContent = 'AdminPanel Automation Command Center';
                  document.querySelectorAll('.test-name').forEach((node, index) => {
                    node.setAttribute('data-case-index', String(index + 1).padStart(2, '0'));
                  });
                });
                """;
    }
}
