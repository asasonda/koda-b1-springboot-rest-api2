package com.kodaticketing.koda_ticket.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import com.kodaticketing.koda_ticket.Exception.TicketRuleViolationException;
import com.kodaticketing.koda_ticket.dto.TicketPageResponse;
import com.kodaticketing.koda_ticket.dto.TicketRequest;
import com.kodaticketing.koda_ticket.dto.TicketResponse;
import com.kodaticketing.koda_ticket.services.TicketService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

import java.net.URI;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;



@Tag(name = "Ticket", description = "Ticket Management Api")
@RestController
@RequestMapping("/api/v1/ticket")
public class TicketController {
    private final TicketService service;

    public TicketController(TicketService service) {
        this.service = Objects.requireNonNull(service);
    }

    @Operation(summary = "Get Product by ID", description = "Info Product by ID")
        @ApiResponses({
                        @ApiResponse(responseCode = "200", description = "Product found"),
                        @ApiResponse(responseCode = "400", description = "Invalid product ID", content = @Content(mediaType = "application/problem+json", schema = @Schema(implementation = ProblemDetail.class))),
                        @ApiResponse(responseCode = "404", description = "Product not found", content = @Content(mediaType = "application/problem+json", schema = @Schema(implementation = ProblemDetail.class))),
        })

    @GetMapping()
    public ResponseEntity<List<TicketResponse>> getAll() {
        List<TicketResponse> responses = service.getAllTicket().stream().map(TicketResponse::from).toList();
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TicketResponse> findById(@PathVariable("id") long id) {
        if(id <= 0){
            return ResponseEntity.badRequest().build();
        }

        return ResponseEntity.of(service.findById(id).map(TicketResponse::from));
    }

    @PostMapping
    public ResponseEntity<TicketResponse> addTicket(@Valid @RequestBody TicketRequest request) {
        var create  = service.addTicket(request.evenName(), request.price(), request.availableStock());

        URI location = UriComponentsBuilder.fromPath("/api/v1/ticket/{id}").buildAndExpand(create.id()).toUri();

        return ResponseEntity.created(location).body(TicketResponse.from(create));
    }

    @GetMapping("/pagination")
    public ResponseEntity<TicketPageResponse> findPage(
        @RequestParam(name = "afterId", defaultValue = "0") @PositiveOrZero long afterId,
        @RequestParam(name = "size", defaultValue = "10") @Min(1) @Max(100) int size
    ) {
        var page = service.findPage(afterId, size);
        var response = TicketPageResponse.from(page);
        return ResponseEntity.ok(response);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<TicketResponse> update(
        @PathVariable("id") @Positive long id, @Valid @RequestBody TicketRequest request
    ) {
        return ResponseEntity.of(service.update(id, request.evenName(), request.price(), request.availableStock()).map(TicketResponse::from));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") @Positive long id){
        boolean deleted = service.deleteById(id);
        return  deleted ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }

    @ExceptionHandler(TicketRuleViolationException.class)
    public ResponseEntity<Map<String, String>> handleBusinessRule(TicketRuleViolationException e){
        return ResponseEntity.status(422).body(Map.of("message", e.getMessage()));
    }
}
