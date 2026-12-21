package fr.stageflow;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;

interface UserRepository extends JpaRepository<AppUser,Long> { Optional<AppUser> findByUsername(String username); List<AppUser> findByRoleAndProgram(Role role,String program); }
interface OfferRepository extends JpaRepository<InternshipOffer,Long> {
    List<InternshipOffer> findByOwner_Company(String company);
    List<InternshipOffer> findByProgramAndStatus(String program,OfferStatus status);
    List<InternshipOffer> findByProgram(String program);
    List<InternshipOffer> findByStatus(OfferStatus status);
}
interface ApplicationRepository extends JpaRepository<InternshipApplication,Long> {
    List<InternshipApplication> findByStudentId(Long id);
    List<InternshipApplication> findByOfferId(Long id);
    long countByStudentIdAndStatusIn(Long id,Collection<ApplicationStatus> statuses);
    boolean existsByStudentIdAndOfferId(Long studentId,Long offerId);
    long countByOffer_Program(String program);
}
interface HistoryRepository extends JpaRepository<StatusHistory,Long> { List<StatusHistory> findByEntityTypeAndEntityIdOrderByChangedAtDesc(String type,Long id); }
