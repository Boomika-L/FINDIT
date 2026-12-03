
package com.findit.finditt.controller;

import com.findit.finditt.dto.ClaimRequest;
import com.findit.finditt.entity.Claim;
import com.findit.finditt.service.ClaimService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/claims")
@RequiredArgsConstructor
public class ClaimController {

    private final ClaimService claimService;

    @PostMapping("/submit")
    public ResponseEntity<Claim> submitClaim(
            @RequestBody ClaimRequest request) {

        Claim claim = claimService.submitClaim(request);

        return ResponseEntity.ok(claim);
    }

    @GetMapping("/item/{itemId}")
    public ResponseEntity<?> getClaimsForItem(@PathVariable Long itemId) {

        return ResponseEntity.ok(
                claimService.getClaimsForItem(itemId)
        );
    }


    @PutMapping("/{claimId}/status")
    public ResponseEntity<?> updateClaimStatus(
            @PathVariable Long claimId,
            @RequestParam String status) {

        return ResponseEntity.ok(
                claimService.updateClaimStatus(claimId, status)
        );
    }
    @GetMapping("/my-claims")
    public ResponseEntity<List<Claim>> getMyClaims() {

        return ResponseEntity.ok(
                claimService.getMyClaims()
        );
    }
}
