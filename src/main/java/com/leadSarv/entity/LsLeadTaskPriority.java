package com.leadSarv.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "ls_lead_task_priority")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LsLeadTaskPriority extends BaseAuditEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "task_priority", nullable = false, length = 100)
    private String taskPriority;

    @Column(name = "task_priority_desc", length = 255)
    private String taskPriorityDesc;
}
