package fr.stageflow;

import jakarta.persistence.*;
import java.time.Instant;

enum Role { ETUDIANT, TUTEUR, RESPONSABLE }
enum OfferStatus { BROUILLON, SOUMISE, PUBLIEE, POURVUE }
enum ApplicationStatus { SOUMISE, EN_ETUDE, RETENUE, REFUSEE, RETIREE, ACCEPTEE }

@Entity @Table(name="app_users")
class AppUser {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
    @Column(unique=true, nullable=false) public String username;
    @Column(nullable=false) public String password;
    @Enumerated(EnumType.STRING) @Column(nullable=false) public Role role;
    public String program; public String company; public String displayName;
    protected AppUser() {}
    AppUser(String username, String password, Role role, String program, String company, String displayName) { this.username=username; this.password=password; this.role=role; this.program=program; this.company=company; this.displayName=displayName; }
}

@Entity class InternshipOffer {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
    @ManyToOne(optional=false) public AppUser owner;
    @Column(nullable=false) public String title;
    @Column(nullable=false,length=4000) public String description;
    @Column(nullable=false) public String program;
    @Column(nullable=false) public int durationWeeks;
    @Column(nullable=false) public String location;
    @Column(nullable=false) public int positions;
    public int filledPositions;
    @Enumerated(EnumType.STRING) @Column(nullable=false) public OfferStatus status=OfferStatus.BROUILLON;
    public String refusalReason;
    protected InternshipOffer() {}
    InternshipOffer(AppUser owner,String title,String description,String program,int durationWeeks,String location,int positions) { this.owner=owner; this.title=title; this.description=description; this.program=program; this.durationWeeks=durationWeeks; this.location=location; this.positions=positions; }
}

@Entity @Table(uniqueConstraints=@UniqueConstraint(columnNames={"student_id","offer_id"}))
class InternshipApplication {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
    @ManyToOne(optional=false) public AppUser student;
    @ManyToOne(optional=false) public InternshipOffer offer;
    @Column(nullable=false,length=5000) public String letter;
    @Enumerated(EnumType.STRING) @Column(nullable=false) public ApplicationStatus status=ApplicationStatus.SOUMISE;
    protected InternshipApplication() {}
    InternshipApplication(AppUser student,InternshipOffer offer,String letter) { this.student=student; this.offer=offer; this.letter=letter; }
}

@Entity class StatusHistory {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
    public String entityType; public Long entityId; public String oldStatus; public String newStatus; public String actor;
    @Column(nullable=false) public Instant changedAt=Instant.now();
    protected StatusHistory() {}
    StatusHistory(String entityType,Long entityId,String oldStatus,String newStatus,String actor) { this.entityType=entityType; this.entityId=entityId; this.oldStatus=oldStatus; this.newStatus=newStatus; this.actor=actor; }
}
