package me.vmachohan.time_ledger.entity.earnings;

import jakarta.persistence.*;
import lombok.*;
import me.vmachohan.time_ledger.entity.job.Job;

// * export type JobEarnings = {
//        * jobId: string;
// * jobName: string;
// * hours: number;
// * gross: number;
// * tax: number;
// * net: number;
// *


@Entity
@Table(name = "job_earnings")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class JobEarnings {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String Id;

    @ManyToOne
    @JoinColumn(name = "job_id")
    private Job job;

    private double hours;
    private double taxPercentage;
    private double net;
    private double gross;



}
