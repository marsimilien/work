package com.work.work;


import com.work.work.model.Job;

import java.util.List;

public interface JobService {

    List<Job> findAll();
    List<Job>  createJob(Job job);
    Job delteJobByID(Long jobID);

    Job getJobById(Long id);

    Job editJobById(Long id);

    boolean updateJob(Long id, Job updatedJob);
}
