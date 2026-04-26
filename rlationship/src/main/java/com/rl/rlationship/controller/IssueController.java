package com.rl.rlationship.controller;

import com.rl.rlationship.model.Issue;
import com.rl.rlationship.model.User;
import com.rl.rlationship.repositoriy.IssueRepository;
import com.rl.rlationship.repositoriy.UserRepository;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/Issue/")
public class IssueController {
private IssueRepository issueRepository;
private UserRepository userRepository;

    public IssueController(UserRepository userRepository, IssueRepository issueRepository) {
        this.userRepository = userRepository;
        this.issueRepository = issueRepository;
    }

    @PostMapping("/add/{id}")
    public void addIssue(@RequestBody Issue issue, @PathVariable Long id){
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
       Issue newIssue=new Issue();
       newIssue.setDescription(issue.getDescription());
       newIssue.setType(issue.getType());
        newIssue.setUser(user);
        user.getIssues().add(newIssue);
        issueRepository.save(newIssue);
    }
    @RequestMapping("/get/{id}")
    public Optional<Issue> getIssue(@PathVariable Long id){
        return  issueRepository.findById(id);
    }
}
