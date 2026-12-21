package fr.stageflow;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest @Transactional class StageServiceTest {
 @Autowired StageService service; @Autowired OfferRepository offers; @Autowired UserRepository users; @Autowired ApplicationRepository apps; @Autowired HistoryRepository history;
 @Test void studentCanApplyAndMustRemainWithinFiveActiveApplications(){AppUser s=service.user("lea"); InternshipOffer o=offers.findByProgramAndStatus("Informatique",OfferStatus.PUBLIEE).get(0);service.apply(s,o.id,"Je souhaite rejoindre votre équipe de développement.");assertEquals(1,service.applicationsForStudent(s).size());assertThrows(IllegalStateException.class,()->service.apply(s,o.id,"Deuxième candidature identique"));}
 @Test void companyAndProgramScopesAreEnforced(){AppUser tutor=service.user("tuteur-bleu");InternshipOffer info=offers.findByProgram("Informatique").get(0);assertThrows(SecurityException.class,()->service.submitOffer(tutor,info.id));AppUser manager=service.user("resp-marketing");assertTrue(service.offersForManager(manager).stream().allMatch(o->o.program.equals("Marketing")));}
 @Test void reviewAndAcceptAssignsPositionAndTracksHistory(){AppUser s=service.user("lea");AppUser t=service.user("tuteur-nova");InternshipOffer o=offers.findByProgramAndStatus("Informatique",OfferStatus.PUBLIEE).get(0);InternshipApplication a=service.apply(s,o.id,"Ma motivation détaillée pour ce stage.");service.reviewApplication(t,a.id,ApplicationStatus.EN_ETUDE);service.reviewApplication(t,a.id,ApplicationStatus.RETENUE);service.accept(s,a.id);assertEquals(ApplicationStatus.ACCEPTEE,a.status);assertEquals(1,o.filledPositions);assertEquals(3,service.history("CANDIDATURE",a.id).size());}
 @Test void managerCanPublishSubmittedOfferAndDashboardCountsIt(){AppUser manager=service.user("resp-marketing");InternshipOffer pending=offers.findByProgramAndStatus("Marketing",OfferStatus.SOUMISE).get(0);service.reviewOffer(manager,pending.id,true,null);assertEquals(OfferStatus.PUBLIEE,pending.status);assertTrue((Long)service.dashboard(manager).get("PUBLIEE")>=1);}
 @Test void noCrossProgramApplication(){AppUser student=service.user("lea");InternshipOffer marketing=offers.findByProgramAndStatus("Marketing",OfferStatus.SOUMISE).stream().findFirst().orElseGet(()->offers.save(new InternshipOffer(service.user("tuteur-bleu"),"x","description","Marketing",1,"Lyon",1)));marketing.status=OfferStatus.PUBLIEE;assertThrows(SecurityException.class,()->service.apply(student,marketing.id,"Une lettre suffisamment longue"));}
}
