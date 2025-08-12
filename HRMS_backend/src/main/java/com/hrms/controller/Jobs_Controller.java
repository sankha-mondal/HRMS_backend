package com.hrms.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.hrms.entity.Jobs;
import com.hrms.exception.ResourceNotFoundException;
import com.hrms.payload.ApiResponse;
import com.hrms.repository.Jobs_Repository;
import com.hrms.service.Jobs_Service;

@ResponseBody
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/jobs")		//  http://localhost:9090/jobs
public class Jobs_Controller {
	
	@Autowired
	Jobs_Repository jobsRepo;
	
	@Autowired
	Jobs_Service jobsService;
	
	@GetMapping("/")
	public String getMessage() {
		return "Hello World";
	}
	
//********************************************* : CRUD Operation : *****************************************************	  
//======================================================================================================================

	//  Retrieve Operation:-  Op:1 
	//	http://localhost:9090/jobs/getAll
	
	@GetMapping("/getAll")
	public ResponseEntity<List<Jobs>> getAllJobs() {
	    List<Jobs> jobs = new ArrayList<Jobs>();
	    jobsRepo.findAll().forEach(jobs::add);
		
	    if (jobs.isEmpty()) {
	      return new ResponseEntity<>(HttpStatus.NO_CONTENT);
	    }
		 return new ResponseEntity<>(jobs, HttpStatus.OK);
	  }
	
//=======================================================================================================================================

	  //  Retrieve data by Job-id :-  Op:2
	  //  http://localhost:9090/jobs/getJobByjobId/{jobId}

	  @GetMapping("/getJobByjobId/{jobId}")
	  public ResponseEntity<Jobs> etJobByjobId(@PathVariable("jobId") String jobId) {
		  
		  Jobs job = jobsRepo.findById(jobId)
				  .orElseThrow(() -> new ResourceNotFoundException("Not found Job with this Id: " + jobId));
	
	    	return new ResponseEntity<>(job, HttpStatus.OK);
	  }
	  
//=======================================================================================================================================
  
	  //  Insert Operation:-    Op:3
	  //  http://localhost:9090/jobs/store
	  
	  @PostMapping(value="store", consumes = MediaType.APPLICATION_JSON_VALUE)
	  public String storeJobs(@RequestBody Jobs job) {
		  System.out.println(job.getJobId());
		  
		  return jobsService.storeJobs(job);
	  }
	  
//=======================================================================================================================================  

	  //  Update Operation:-   Op:4
	  //  http://localhost:9090/jobs/update/{jobId}
	  
	  @PutMapping("/update/{jobId}")
	  public ResponseEntity<Jobs> updateJobs(@PathVariable("jobId") String jobId, 
			  									@RequestBody Jobs jobReq) {
		  
		  Jobs _job = jobsRepo.findById(jobId)
				  .orElseThrow(() -> new ResourceNotFoundException("Not found Job with Job Id = " + jobId));
	
			  _job.setJobName(jobReq.getJobName());
			  _job.setJobDescription(jobReq.getJobDescription());
			  _job.setJobLocation(jobReq.getJobLocation());
			  _job.setSkills(jobReq.getSkills());
			  _job.setOpenings(jobReq.getOpenings());
			  _job.setExperience(jobReq.getExperience());
			  _job.setJobRole(jobReq.getJobRole());
			  _job.setEmploymentType(jobReq.getEmploymentType());
			  _job.setSalaryRange(jobReq.getSalaryRange());
			  _job.setPostedDate(jobReq.getPostedDate());
			  _job.setStatus(jobReq.getStatus());
		//  _passenger.setBooking(passReq.getBooking());  // Don't do this bcoz it will store null at the time of Update. 
		    
	    return new ResponseEntity<>(jobsRepo.save(_job), HttpStatus.OK);
	  }

//=======================================================================================================================================
	  
	  //  Delete Operation by Id:-   Op:5
	  //  http://localhost:9090/jobs/delete/{jobId}
	  
	  @DeleteMapping("/delete/{jobId}")
	  public ResponseEntity<ApiResponse> deleteJob(@PathVariable("jobId") String jobId) {
		  
		  Jobs job_Id = jobsRepo.findById(jobId)
			        .orElseThrow(() -> new ResourceNotFoundException("Not found Job with Id = " + jobId));
		  
		  jobsRepo.deleteById(jobId);
	    
	    //return new ResponseEntity<>(HttpStatus.NO_CONTENT);
		  return new ResponseEntity<ApiResponse>(new ApiResponse("Job details deleted Successfully", true), HttpStatus.OK);
	  }
	  
//=======================================================================================================================================
	    
	  
}
