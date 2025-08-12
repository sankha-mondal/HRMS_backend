package com.hrms.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hrms.entity.Jobs;
import com.hrms.repository.Jobs_Repository;

@Service
public class Jobs_Service {
	
	@Autowired
	Jobs_Repository jobsRepo;
	
// ==========================================================================================
	
	//  Insert Operation by Id-Unique jobId:-    Op:3
	
	public String storeJobs(Jobs job) {
		boolean res = jobsRepo.existsById(job.getJobId());
		System.out.println(res);
		if(res) {
			return "Job details didn't store...\nYou have already added...";
		}
		else {
			jobsRepo.save(job);
			return "Job("+ job.getJobName() +") added successfully...";
		}
	}	
}
