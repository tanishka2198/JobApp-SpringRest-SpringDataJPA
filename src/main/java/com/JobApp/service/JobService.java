package com.JobApp.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.JobApp.entity.JobPost;
import com.JobApp.repository.JobRepo;

@Service
public class JobService {

	@Autowired
	private JobRepo repo;

	// method to add a jobPost
	public void addJob(JobPost jobPost) {
		repo.save(jobPost);

	}

	// method to return all JobPosts
	public List<JobPost> getAllJobs() {
		return repo.findAll();

	}

	public JobPost getJob(int postId) {
		// TODO Auto-generated method stub
		return repo.findById(postId).orElse(new JobPost());
	}

	public void updateJob(JobPost jobPost) {
		// TODO Auto-generated method stub
		repo.save(jobPost);
	}

	public void deleteJob(int postId) {
		// TODO Auto-generated method stub
		repo.deleteById(postId);;
	}

	public void load() {
		// TODO Auto-generated method stub
		List<JobPost> jobs = 
				new ArrayList<>(List.of(
						new JobPost(1, "Software Engineer", "Tech- Exciting opportunity for a skilled software engineer.", 3, List.of("Java", "Spring", "SQL")),
						new JobPost(2, "Data Scientist", "Tech- Join our data science team and work on cutting-edge projects.", 5, List.of("Python", "Machine Learning", "TensorFlow")),
						 new JobPost(3, "Frontend Developer", "Tech- Create amazing user interfaces with our talented frontend team.", 2, List.of("JavaScript", "React", "CSS")),
						 new JobPost(4, "Network Engineer", "Tech- Design and maintain our robust network infrastructure.", 4, List.of("Cisco", "Routing", "Firewalls")),
						 new JobPost(5, "UX Designer", "Tech- Shape the user experience with your creative design skills.", 3, List.of("UI/UX Design", "Adobe XD", "Prototyping"))

				));
		repo.saveAll(jobs);		
	}

	public List<JobPost> search(String keyword) {
		// TODO Auto-generated method stub
		return repo.findByPostProfileContainingOrPostDescContainingIgnoreCase(keyword, keyword);
	}

}


