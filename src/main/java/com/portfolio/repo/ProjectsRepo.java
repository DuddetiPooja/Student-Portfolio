package com.portfolio.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.portfolio.model.MyProjects;

public interface ProjectsRepo extends JpaRepository<MyProjects,Integer>{

}
