package me.vmachohan.time_ledger.entity.earnings;

import jakarta.persistence.*;
import lombok.*;

/**
 * export type Earnings = {
 *  month: string; // YYYY-MM
 * totalHours: number;
 * grossEarnings: number;
 * taxAmount: number;
 * netEarnings: number;
 * breakdownByJob: JobEarnings[];
 * };

 */
@Entity
@Table( name = "earnings")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Earnings {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;



}
