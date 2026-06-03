package pw.gmvr.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import pw.gmvr.dto.ApiErrorDto;
import pw.gmvr.dto.ProblemDto;
import pw.gmvr.exception.ProblemNotFoundException;
import pw.gmvr.service.ProblemService;

import java.time.OffsetDateTime;

@RestController
@RequestMapping("/problem")
@RequiredArgsConstructor
public class ProblemController {
    @Autowired
    ProblemService problemService;

    @GetMapping("/{problemId}")
    public ProblemDto getProblem(@PathVariable Long problemId) throws ProblemNotFoundException {
        return problemService.getProblem(problemId);
    }

    @PostMapping("")
    public ProblemDto createProblem(@Valid @RequestBody ProblemDto problemDto) {
        return problemService.createProblem(problemDto);
    }

    @ExceptionHandler
    public ResponseEntity<ApiErrorDto> problemNotFoundExceptionHandler(ProblemNotFoundException ex) {
        return new ResponseEntity<>(
                new ApiErrorDto(OffsetDateTime.now(), ex.getMessage()),
                HttpStatus.NOT_FOUND
        );
    }

    @ExceptionHandler
    public ResponseEntity<ApiErrorDto> argumentsValidationExceptionHandler(MethodArgumentNotValidException ex) {
        return new ResponseEntity<>(
                new ApiErrorDto(OffsetDateTime.now(), ex.getBindingResult().getAllErrors().get(0).getDefaultMessage()),
                HttpStatus.BAD_REQUEST
        );
    }

}

