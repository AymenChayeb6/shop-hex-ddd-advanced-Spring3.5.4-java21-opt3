package com.example.shop.application.web.error;
import com.example.shop.domain.order.model.DomainException; import org.springframework.http.*; import org.springframework.web.bind.MethodArgumentNotValidException; import org.springframework.web.bind.annotation.*; import jakarta.servlet.http.HttpServletRequest;
@ControllerAdvice public class GlobalExceptionHandler {
  @ExceptionHandler(MethodArgumentNotValidException.class)
  ResponseEntity<ProblemDetail> validation(MethodArgumentNotValidException ex, HttpServletRequest req){
    ProblemDetail pd = ProblemDetail.forStatus(HttpStatus.BAD_REQUEST);
    pd.setTitle("Validation error");
    String detail = ex.getBindingResult().getFieldErrors().stream().map(e->e.getField()+": "+e.getDefaultMessage()).findFirst().orElse("Invalid input");
    pd.setDetail(detail); pd.setProperty("path", req.getRequestURI()); return ResponseEntity.badRequest().body(pd);
  }
  @ExceptionHandler(DomainException.class)
  ResponseEntity<ProblemDetail> domain(DomainException ex, HttpServletRequest req){
    ProblemDetail pd = ProblemDetail.forStatus(HttpStatus.BAD_REQUEST); pd.setTitle("Domain Error"); pd.setDetail(ex.getMessage()); pd.setProperty("path", req.getRequestURI()); return ResponseEntity.badRequest().body(pd);
  }
  @ExceptionHandler(RuntimeException.class)
  ResponseEntity<ProblemDetail> runtime(RuntimeException ex, HttpServletRequest req){
    ProblemDetail pd = ProblemDetail.forStatus(HttpStatus.INTERNAL_SERVER_ERROR); pd.setTitle("Internal Server Error"); pd.setDetail(ex.getMessage()); pd.setProperty("path", req.getRequestURI()); return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(pd);
  }
}
