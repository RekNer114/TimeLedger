package me.vmachohan.time_ledger.dto;

public record JobRequest(
        String name,
        String type,
        Double hourlyRate,
        Double monthlySalary,
        Double taxRate,
        String color
) {}
