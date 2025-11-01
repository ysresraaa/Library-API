package com.esray.library_api.controllers;

import java.util.Map;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.esray.library_api.dto.loan.LoanCreateRequest;
import com.esray.library_api.services.LoanService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/loans")
@RequiredArgsConstructor
public class LoanController {
  private final LoanService service;

  @PostMapping("/borrow")
  public ResponseEntity<Map<String, Object>> borrow(@RequestBody LoanCreateRequest req) {
    var id = service.borrow(req);
    return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("key", id));
  }

  @PostMapping("/{loanKey}/return")
  public ResponseEntity<Void> ret(@PathVariable UUID loanKey) {
    service.returnBook(loanKey);
    return ResponseEntity.noContent().build();
  }

  @GetMapping
  public ResponseEntity<?> getAll() {
    var loans = service.getAll();
    if (loans.isEmpty())
      return ResponseEntity.status(HttpStatus.NOT_FOUND)
          .body(Map.of("message", "Hiç ödünç kaydı bulunamadı."));
    return ResponseEntity.ok(loans);
  }
}
