package com.rl.rlationship.repositoriy;

import com.rl.rlationship.model.Issue;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IssueRepository extends JpaRepository<Issue,Long> {
}
