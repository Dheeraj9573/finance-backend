package com.finance.finance.dto;

public class DashboardResponse {

    public double totalIncome;
    public double totalExpense;
    public double balance;

    public DashboardResponse(double income, double expense) {
        this.totalIncome = income;
        this.totalExpense = expense;
        this.balance = income - expense;
    }
}