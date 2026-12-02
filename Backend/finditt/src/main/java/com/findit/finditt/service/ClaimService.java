
package com.findit.finditt.service;

import com.findit.finditt.dto.ClaimRequest;
import com.findit.finditt.entity.Claim;
import com.findit.finditt.entity.Item;
import com.findit.finditt.repositoty.ClaimRepository;
import com.findit.finditt.repositoty.ItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ClaimService {

    private final ClaimRepository claimRepository;
    private final ItemRepository itemRepository;

    public Claim submitClaim(ClaimRequest request) {


        String email = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();


        Item item = itemRepository.findById(request.getItemId())
                .orElseThrow(() -> new RuntimeException("Item not found"));


        if (!"FOUND".equalsIgnoreCase(item.getStatus())) {
            throw new RuntimeException("Only found items can be claimed");
        }


        if (email.equalsIgnoreCase(item.getUserEmail())) {
            throw new RuntimeException("You cannot claim your own item");
        }


        boolean alreadyClaimed = claimRepository
                .existsByItemIdAndClaimantEmailAndStatus(
                        request.getItemId(), email, "PENDING"
                );

        if (alreadyClaimed) {
            throw new RuntimeException("You have already submitted a claim");
        }

        // Create claim
        Claim claim = new Claim();
        claim.setItemId(request.getItemId());
        claim.setClaimantEmail(email);
        claim.setMessage(request.getMessage());
        claim.setStatus("PENDING");

        return claimRepository.save(claim);
    }
}
