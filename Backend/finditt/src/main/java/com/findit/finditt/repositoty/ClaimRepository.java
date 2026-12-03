
package com.findit.finditt.repositoty;

import com.findit.finditt.entity.Claim;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ClaimRepository extends JpaRepository<Claim, Long> {

    List<Claim> findByClaimantEmail(String claimantEmail);

    List<Claim> findByItemId(Long itemId);
    boolean existsByItemIdAndClaimantEmailAndStatus(
            Long itemId,
            String claimantEmail,
            String status
    );
    List<Claim> findByItemIdAndStatus(Long itemId, String status);
}
