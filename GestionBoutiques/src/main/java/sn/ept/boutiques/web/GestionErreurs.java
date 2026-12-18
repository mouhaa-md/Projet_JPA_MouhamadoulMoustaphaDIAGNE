package sn.ept.boutiques.web;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import sn.ept.boutiques.service.RegleMetierException;

@RestControllerAdvice
public class GestionErreurs {

    @ExceptionHandler(EntityNotFoundException.class)
    ProblemDetail introuvable(EntityNotFoundException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());
    }

    @ExceptionHandler(RegleMetierException.class)
    ProblemDetail regle(RegleMetierException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, e.getMessage());
    }

    @ExceptionHandler(ObjectOptimisticLockingFailureException.class)
    ProblemDetail concurrence() {
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, "Donnee modifiee par un autre utilisateur");
    }
}
