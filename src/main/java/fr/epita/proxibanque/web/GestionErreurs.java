package fr.epita.proxibanque.web;

import fr.epita.proxibanque.exception.OperationRefuseeException;
import fr.epita.proxibanque.exception.RessourceIntrouvableException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GestionErreurs {

    @ExceptionHandler(RessourceIntrouvableException.class)
    public ProblemDetail introuvable(RessourceIntrouvableException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());
    }

    @ExceptionHandler(OperationRefuseeException.class)
    public ProblemDetail refusee(OperationRefuseeException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.UNPROCESSABLE_CONTENT, e.getMessage());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ProblemDetail invalide(MethodArgumentNotValidException e) {
        StringBuilder detail = new StringBuilder();
        for (FieldError erreur : e.getBindingResult().getFieldErrors()) {
            detail.append(erreur.getField()).append(" : ").append(erreur.getDefaultMessage()).append(". ");
        }
        return ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, detail.toString().trim());
    }
}
