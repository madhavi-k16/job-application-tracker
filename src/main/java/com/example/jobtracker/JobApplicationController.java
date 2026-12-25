package com.example.jobtracker;
import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/applications")
public class JobApplicationController {
	
	    private final JobApplicationRepository repo;

	    public JobApplicationController(JobApplicationRepository repo) {
	        this.repo = repo;
	    }

	    @PostMapping
	    public JobApplication add(@RequestBody JobApplication app) {
	        return repo.save(app);
	    }

	    @GetMapping
	    public List<JobApplication> all(
	    	@RequestParam(name = "status", required = false) String status) {
	    	if (status == null) return repo.findAll();
	        return repo.findByStatus(status);
	    }
	    @PutMapping("/{id}")
	    public JobApplication update(@PathVariable("id") Long id,
	                                 @RequestBody JobApplication app) {
	        app.setId(id);
	        return repo.save(app);s
	    }

	    @DeleteMapping("/{id}")
	    public void delete(@PathVariable("id") Long id) {
	        repo.deleteById(id);
	    }
	}  // this is for receives requests and returns answers
 
