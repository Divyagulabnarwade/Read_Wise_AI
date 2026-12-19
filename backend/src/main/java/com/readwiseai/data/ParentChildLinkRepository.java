package com.readwiseai.data;
import com.readwiseai.model.ParentChildLink;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface ParentChildLinkRepository extends JpaRepository<ParentChildLink,Long> {
 boolean existsByParentIdAndChildIdAndStatus(Long parentId, Long childId, String status);
 List<ParentChildLink> findByChildIdAndStatusOrderByCreatedAtDesc(Long childId, String status);
 List<ParentChildLink> findByParentIdAndStatusOrderByCreatedAtDesc(Long parentId, String status);
}
