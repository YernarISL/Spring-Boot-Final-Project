package kbtu.kz.plantsnetworking.repository;

import kbtu.kz.plantsnetworking.domain.Post;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface PostRepository extends JpaRepository<Post, UUID> {
}
