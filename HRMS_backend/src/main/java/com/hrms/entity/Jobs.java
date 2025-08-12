package com.hrms.entity;



import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "Jobs")
public class Jobs {
	
	@Id
	@Column(name="jobId", unique=true)
	private String jobId;
	
	@Column(name="jobName")
	private String jobName;
	
	@Column(name="jobDescription")
	private String jobDescription;
	
	@Column(name="jobLocation")
	private String jobLocation;
	
	@Column(name="skills")
	private List<String> skills = new ArrayList<>();
	
	@Column(name="openings")
	private String openings;
	
	@Column(name="experience")
	private String experience;
	
	@Column(name="jobRole")
	private String jobRole;
	
	@Column(name="employmentType")
	private String employmentType;
	
	@Column(name="salaryRange")
	private String salaryRange;
	
	@Column(name="postedDate")
	private String postedDate;
	
	@Column(name="status")
	private String status;
	
	/**
	 * {
	    "jobId": "JOB123462",
	    "jobName": "Mobile App Developer",
	    "jobDescription": "Develop and maintain cross-platform mobile applications using Flutter for Android and iOS platforms.",
	    "jobLocation": "Mumbai, India",
	    "skills": ["Flutter", "Dart", "Firebase", "REST APIs", "Git"],
	    "openings": 3,
	    "experience": "1-3 years",
	    "jobRole": "Mobile Developer",
	    "employmentType": "Full-Time",
	    "salaryRange": "₹6,50,000 - ₹9,50,000 per annum",
	    "postedDate": "2025-08-03",
	    "status": "Yet to Approve"
	   }
	 * @return
	 */

	public String getJobId() {
		return jobId;
	}

	public void setJobId(String jobId) {
		this.jobId = jobId;
	}

	public String getJobName() {
		return jobName;
	}

	public void setJobName(String jobName) {
		this.jobName = jobName;
	}

	public String getJobDescription() {
		return jobDescription;
	}

	public void setJobDescription(String jobDescription) {
		this.jobDescription = jobDescription;
	}

	public String getJobLocation() {
		return jobLocation;
	}

	public void setJobLocation(String jobLocation) {
		this.jobLocation = jobLocation;
	}

	public List<String> getSkills() {
		return skills;
	}

	public void setSkills(List<String> skills) {
		this.skills = skills;
	}

	public String getOpenings() {
		return openings;
	}

	public void setOpenings(String openings) {
		this.openings = openings;
	}

	public String getExperience() {
		return experience;
	}

	public void setExperience(String experience) {
		this.experience = experience;
	}

	public String getJobRole() {
		return jobRole;
	}

	public void setJobRole(String jobRole) {
		this.jobRole = jobRole;
	}

	public String getEmploymentType() {
		return employmentType;
	}

	public void setEmploymentType(String employmentType) {
		this.employmentType = employmentType;
	}

	public String getSalaryRange() {
		return salaryRange;
	}

	public void setSalaryRange(String salaryRange) {
		this.salaryRange = salaryRange;
	}

	public String getPostedDate() {
		return postedDate;
	}

	public void setPostedDate(String postedDate) {
		this.postedDate = postedDate;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	@Override
	public String toString() {
		return "Jobs [jobId=" + jobId + ", jobName=" + jobName + ", jobDescription=" + jobDescription + ", jobLocation="
				+ jobLocation + ", skills=" + skills + ", openings=" + openings + ", experience=" + experience
				+ ", jobRole=" + jobRole + ", employmentType=" + employmentType + ", salaryRange=" + salaryRange
				+ ", postedDate=" + postedDate + ", status=" + status + "]";
	}

	public Jobs(String jobId, String jobName, String jobDescription, String jobLocation, List<String> skills,
			String openings, String experience, String jobRole, String employmentType, String salaryRange,
			String postedDate, String status) {
		super();
		this.jobId = jobId;
		this.jobName = jobName;
		this.jobDescription = jobDescription;
		this.jobLocation = jobLocation;
		this.skills = skills;
		this.openings = openings;
		this.experience = experience;
		this.jobRole = jobRole;
		this.employmentType = employmentType;
		this.salaryRange = salaryRange;
		this.postedDate = postedDate;
		this.status = status;
	}

	public Jobs() {
		super();
		// TODO Auto-generated constructor stub
	}

	
	
	
	

}
