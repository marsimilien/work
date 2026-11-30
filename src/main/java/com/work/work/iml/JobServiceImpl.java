package com.work.work.iml;

import com.work.work.JobService;
import com.work.work.model.Job;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class JobServiceImpl implements JobService {
    private List<Job> jobs = new ArrayList<>();

    @Override
    public List<Job> findAll() {
        return jobs;
    }

    ;

    @Override
    public List<Job> createJob(Job job) {
        jobs.add(job);
        return jobs;
    }

    @Override
    public Job delteJobByID(Long jobID) {
        for (var iterator = jobs.iterator(); iterator.hasNext(); ) {
            Job job = iterator.next();
            if (job.getId().equals(jobID)) {
                iterator.remove();
                return job;
            }
        }
        return null;
    }

    @Override
    public Job getJobById(Long id) {
        for (Job job : jobs) {
            if (job.getId().equals(id)) {
                return job;
            }
        }
        return null;
    }

    @Override
    public Job editJobById(Long id) {
        return null;
    }

    @Override
    public boolean updateJob(Long id, Job updatedJob) {
        for (Job job : jobs) {
            if (job.getId().equals(id)) {
                job.setTittle(updatedJob.getTittle());
                job.setDescription(updatedJob.getDescription());
                job.setMinSalary(updatedJob.getMinSalary());
                job.setMaxSalary(updatedJob.getMaxSalary());

                return true;
            }
        ;


    }
        return false;
    }

;;

}
