package com.project_manager.model.entity;

import com.project_manager.validator.ValidDate;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@ValidDate
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "projects")
public class Project {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Tên dự án không được để trống")
    @Size(min = 5, max = 100, message = "Tên dự án phải >= 5 và <= 100")
    private String projectName;

    @NotBlank(message = "Khách hàng không được để trống")
    @Size(min = 2, max = 100, message = "Khách hàng phải >= 2 và <= 100")
    private String client;

    @NotNull(message = "Ngày bắt đầu không được để trống")
    @PastOrPresent(message = "Ngày bắt đầu phải là ngày trong quá khứ hoặc hiện tại")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate startDate;

    @NotNull(message = "Ngày kết thúc không được để trống")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate endDate;

    @NotNull(message = "Ngân sách không được để trống")
    @Min(value = 10000000, message = "Ngân sách phải >= 10.000.000 và <= 1.000.000.000")
    @Max(value = 1000000000, message = "Ngân sách phải >= 10.000.000 và <= 1.000.000.000")
    private Double budget;

    @NotBlank
    private String status;
}
