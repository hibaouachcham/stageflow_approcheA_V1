package fr.stageflow;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.Authentication;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.util.*;

@Controller
class WebController {
 private final StageService service; WebController(StageService service){this.service=service;}
 private AppUser current(Authentication a){return service.user(a.getName());}
 @GetMapping("/login") String login(){return "login";}
 @GetMapping("/") String home(Authentication a){return switch(current(a).role){case ETUDIANT->"redirect:/offres";case TUTEUR->"redirect:/tuteur";case RESPONSABLE->"redirect:/responsable";};}
 @GetMapping("/offres") String offers(Authentication a,@RequestParam(required=false)String q,@RequestParam(required=false)String lieu,Model m){AppUser u=current(a);m.addAttribute("offers",service.offersForStudent(u,q,lieu));m.addAttribute("applications",service.applicationsForStudent(u));m.addAttribute("q",q);m.addAttribute("lieu",lieu);m.addAttribute("user",u);return "student";}
 @PostMapping("/offres/{id}/candidater") String apply(Authentication a,@PathVariable Long id,@RequestParam String lettre,RedirectAttributes r){return act(r,()->service.apply(current(a),id,lettre),"Candidature envoyée.","redirect:/offres");}
 @PostMapping("/candidatures/{id}/retirer") String withdraw(Authentication a,@PathVariable Long id,RedirectAttributes r){return act(r,()->service.withdraw(current(a),id),"Candidature retirée.","redirect:/offres");}
 @PostMapping("/candidatures/{id}/accepter") String accept(Authentication a,@PathVariable Long id,RedirectAttributes r){return act(r,()->service.accept(current(a),id),"Stage accepté.","redirect:/offres");}
 @GetMapping("/tuteur") String tutor(Authentication a,Model m){AppUser u=current(a);m.addAttribute("user",u);m.addAttribute("offers",service.offersForTutor(u));m.addAttribute("applications",service.applicationsForTutor(u));return "tutor";}
 @PostMapping("/tuteur/offres") String create(Authentication a,@RequestParam String titre,@RequestParam String description,@RequestParam String filiere,@RequestParam int duree,@RequestParam String lieu,@RequestParam int postes,RedirectAttributes r){return act(r,()->service.createOffer(current(a),titre,description,filiere,duree,lieu,postes),"Brouillon créé.","redirect:/tuteur");}
 @PostMapping("/tuteur/offres/{id}/modifier") String edit(Authentication a,@PathVariable Long id,@RequestParam String titre,@RequestParam String description,@RequestParam String filiere,@RequestParam int duree,@RequestParam String lieu,@RequestParam int postes,RedirectAttributes r){return act(r,()->service.editOffer(current(a),id,titre,description,filiere,duree,lieu,postes),"Brouillon modifié.","redirect:/tuteur");}
 @PostMapping("/tuteur/offres/{id}/soumettre") String submit(Authentication a,@PathVariable Long id,RedirectAttributes r){return act(r,()->service.submitOffer(current(a),id),"Offre soumise à validation.","redirect:/tuteur");}
 @PostMapping("/tuteur/candidatures/{id}") String review(Authentication a,@PathVariable Long id,@RequestParam String statut,RedirectAttributes r){return act(r,()->service.reviewApplication(current(a),id,ApplicationStatus.valueOf(statut)),"Candidature mise à jour.","redirect:/tuteur");}
 @GetMapping("/responsable") String manager(Authentication a,Model m){AppUser u=current(a);m.addAttribute("user",u);m.addAttribute("offers",service.offersForManager(u));m.addAttribute("stats",service.dashboard(u));return "manager";}
 @PostMapping("/responsable/offres/{id}") String decision(Authentication a,@PathVariable Long id,@RequestParam String decision,@RequestParam(required=false)String motif,RedirectAttributes r){return act(r,()->service.reviewOffer(current(a),id,"publier".equals(decision),motif),"Décision enregistrée.","redirect:/responsable");}
 private String act(RedirectAttributes r,Runnable task,String success,String target){try{task.run();r.addFlashAttribute("success",success);}catch(RuntimeException e){r.addFlashAttribute("error",e.getMessage()==null?"Action impossible.":e.getMessage());}return target;}
}
