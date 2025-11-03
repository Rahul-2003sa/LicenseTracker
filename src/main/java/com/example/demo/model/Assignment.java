package com.example.demo.model;

import java.sql.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name="assignment")
public class Assignment {
	 @Id
	 @GeneratedValue(strategy = GenerationType.IDENTITY)
	 @Column(name="assignment_id")
	 private Integer assignmentId;
	 @ManyToOne
	 @JoinColumn(name="device_id",referencedColumnName="device_id",nullable=false)
	 private Device device;
	 @ManyToOne
	 @JoinColumn(name="license_key",referencedColumnName="license_key",nullable=false)
	 private License license;
	 @Column(nullable=false)
	 private Date date;
}
