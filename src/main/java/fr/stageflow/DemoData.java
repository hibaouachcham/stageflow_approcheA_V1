package fr.stageflow;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration class DemoData {
 @Bean CommandLineRunner seed(UserRepository users,OfferRepository offers,PasswordEncoder encoder){return args->{if(users.count()>0)return;
  AppUser s1=users.save(new AppUser("lea","",Role.ETUDIANT,"Informatique",null,"Léa Martin")); AppUser s2=users.save(new AppUser("noah","",Role.ETUDIANT,"Informatique",null,"Noah Bernard")); AppUser s3=users.save(new AppUser("ines","",Role.ETUDIANT,"Marketing",null,"Inès Petit"));
  AppUser r1=users.save(new AppUser("resp-info","",Role.RESPONSABLE,"Informatique",null,"Responsable Informatique")); AppUser r2=users.save(new AppUser("resp-marketing","",Role.RESPONSABLE,"Marketing",null,"Responsable Marketing"));
  AppUser t1=users.save(new AppUser("tuteur-nova","",Role.TUTEUR,null,"NovaTech","Tuteur NovaTech")); AppUser t2=users.save(new AppUser("tuteur-bleu","",Role.TUTEUR,null,"Studio Bleu","Tuteur Studio Bleu"));
  for(AppUser u:users.findAll()){u.password=encoder.encode("Stage2026!");users.save(u);}
  InternshipOffer published=new InternshipOffer(t1,"Développement d'une application web","Conception d'une interface de gestion avec Java et Spring.","Informatique",16,"Paris",2);published.status=OfferStatus.PUBLIEE;offers.save(published);
  InternshipOffer pending=new InternshipOffer(t2,"Assistant marketing digital","Création de contenus et suivi des campagnes web.","Marketing",12,"Lyon",1);pending.status=OfferStatus.SOUMISE;offers.save(pending);
  offers.save(new InternshipOffer(t1,"Analyse de données","Participation à la création de tableaux de bord.","Informatique",10,"Lille",1));
 };}
}
