package onlinebookshop.controller;

import onlinebookshop.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/reports")
public class ReportController {
    
    @Autowired
    private ReportService reportService;
    
    @GetMapping("/low-stock")
    public String getLowStockBooks(Model model) {
        model.addAttribute("books", reportService.getLowStockBooks());
        return "reports/low-stock";
    }
    
    @GetMapping("/total-sales")
    public String getTotalSales(Model model) {
        model.addAttribute("totalSales", reportService.getTotalSales());
        return "reports/sales";
    }
    
    // Constructor for dependency injection
    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }
    
    // Default constructor
    public ReportController() {}
}