package com.example.serving_web_content.controller.rh;

import com.example.serving_web_content.model.Payroll;
import com.example.serving_web_content.service.PayrollService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/rh/payrolls")
public class PayrollViewController {

    private final PayrollService payrollService;

    @Autowired
    public PayrollViewController(PayrollService payrollService) {
        this.payrollService = payrollService;
    }

    @GetMapping("/{id}/fiche")
    public String viewPayroll(@PathVariable Long id, Model model) {
        Payroll payroll = payrollService.findById(id)
                .orElseThrow(() -> new RuntimeException("Payroll not found"));

        model.addAttribute("payroll", payroll);
        model.addAttribute("employee", payroll.getEmployee());

        return "payroll_fiche";
    }
}
