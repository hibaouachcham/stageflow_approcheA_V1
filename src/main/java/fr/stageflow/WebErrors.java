package fr.stageflow;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;
@ControllerAdvice class WebErrors {
 @ExceptionHandler(SecurityException.class) @ResponseStatus(HttpStatus.FORBIDDEN) String forbidden(Exception e,Model m){m.addAttribute("message","Accès refusé : vous ne pouvez pas consulter ou modifier cette ressource.");return "error";}
}
