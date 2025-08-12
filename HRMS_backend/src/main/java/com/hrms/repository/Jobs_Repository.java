package com.hrms.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hrms.entity.Jobs;

@Repository
public interface Jobs_Repository extends JpaRepository<Jobs, String> {

}
