
package com.findit.finditt.service;

import com.findit.finditt.dto.ClaimRequest;
import com.findit.finditt.entity.Claim;
import com.findit.finditt.entity.Item;
import com.findit.finditt.repositoty.ClaimRepository;
import com.findit.finditt.repositoty.ItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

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


        Claim claim = new Claim();
        claim.setItemId(request.getItemId());
        claim.setClaimantEmail(email);
        claim.setMessage(request.getMessage());
        claim.setStatus("PENDING");

        return claimRepository.save(claim);
    }
    public List<Claim> getClaimsForItem(Long itemId) {

        String email = SecurityContextHolder.getContext()
                .getAuthentication().getName();

        Item item = itemRepository.findById(itemId)
                .orElseThrow(() -> new RuntimeException("Item not found"));

        if (!email.equalsIgnoreCase(item.getUserEmail())) {
            throw new RuntimeException("Only the item owner can view claims");
        }

        return claimRepository.findByItemId(itemId);
    }
    public Claim updateClaimStatus(Long claimId, String status) {

        String email = SecurityContextHolder.getContext()
                .getAuthentication().getName();

        if (!status.equalsIgnoreCase("APPROVED")
                && !status.equalsIgnoreCase("REJECTED")) {
            throw new RuntimeException("Invalid claim status");
        }

        Claim claim = claimRepository.findById(claimId)
                .orElseThrow(() -> new RuntimeException("Claim not found"));

        Item item = itemRepository.findById(claim.getItemId())
                .orElseThrow(() -> new RuntimeException("Item not found"));

        if (!email.equalsIgnoreCase(item.getUserEmail())) {
            throw new RuntimeException("Only the item owner can update claims");
        }

        if (!"PENDING".equalsIgnoreCase(claim.getStatus())) {
            throw new RuntimeException("This claim has already been processed");
        }

        if (status.equalsIgnoreCase("APPROVED")) {

            if (!"FOUND".equalsIgnoreCase(item.getStatus())) {
                throw new RuntimeException("This item is no longer available");
            }

            claim.setStatus("APPROVED");


            item.setStatus("CLAIMED");
            itemRepository.save(item);


            List<Claim> otherClaims =
                    claimRepository.findByItemIdAndStatus(item.getId(), "PENDING");

            for (Claim otherClaim : otherClaims) {
                if (!otherClaim.getId().equals(claimId)) {
                    otherClaim.setStatus("REJECTED");
                }
            }

            claimRepository.saveAll(otherClaims);

        } else {
            claim.setStatus("REJECTED");
        }

        return claimRepository.save(claim);
    }
    public List<Claim> getMyClaims() {

        String email = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        return claimRepository.findByClaimantEmail(email);
    }
}
