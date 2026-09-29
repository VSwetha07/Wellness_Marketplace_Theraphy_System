package com.wellness.therapy.config;

import com.wellness.therapy.model.*;
import com.wellness.therapy.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class DatabaseSeeder implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CommunityPostRepository communityPostRepository;

    @Autowired
    private MedicalHistoryRepository medicalHistoryRepository;

    @Autowired
    private ProfileRepository profileRepository;

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private ReviewRepository reviewRepository;

    @Override
    public void run(String... args) throws Exception {
        // 1. Seed Users
        if (userRepository.findByEmail("demo@example.com").isEmpty()) {
            User demoUser = new User();
            demoUser.setEmail("demo@example.com");
            demoUser.setPassword("password123");
            userRepository.save(demoUser);
        }

        if (userRepository.findByEmail("test@example.com").isEmpty()) {
            User testUser = new User();
            testUser.setEmail("test@example.com");
            testUser.setPassword("password123");
            userRepository.save(testUser);
        }

        if (userRepository.findByEmail("swethavel2006@gmail.com").isEmpty()) {
            User swethaUser = new User();
            swethaUser.setEmail("swethavel2006@gmail.com");
            swethaUser.setPassword("password123");
            userRepository.save(swethaUser);
            System.out.println(">>> Seeded default user: swethavel2006@gmail.com");
        }

        // Seed Profiles
        if (profileRepository.findByUserEmail("swethavel2006@gmail.com").isEmpty()) {
            Profile profile = new Profile();
            profile.setUserEmail("swethavel2006@gmail.com");
            profile.setFirstName("Swetha");
            profile.setLastName("Velkandan");
            profile.setHeadline("Wellness & Mental Health Practitioner");
            profile.setLocation("Chennai, India");
            profile.setWebsite("https://wellness.example.com");
            profile.setInstagram("@swetha_wellness");
            profile.setAboutMe("Passionate about holistic therapy, mindful meditation, and cognitive wellness.");
            profileRepository.save(profile);
        }

        // Seed Sample Bookings
        if (bookingRepository.count() == 0) {
            Booking b1 = new Booking();
            b1.setTherapist("Dr. Sarah");
            b1.setDate("2026-09-15");
            b1.setTime("10:00 AM");
            b1.setCustomerName("Swetha Velkandan");
            b1.setCustomerEmail("swethavel2006@gmail.com");
            b1.setMode("Online");
            b1.setNotes("First consultation on mindfulness therapy");
            b1.setPaymentMethod("Credit Card");
            b1.setStatus("Confirmed");
            bookingRepository.save(b1);

            Booking b2 = new Booking();
            b2.setTherapist("Dr. Mark");
            b2.setDate("2026-09-18");
            b2.setTime("04:00 PM");
            b2.setCustomerName("Swetha Velkandan");
            b2.setCustomerEmail("swethavel2006@gmail.com");
            b2.setMode("Offline");
            b2.setNotes("Follow-up session");
            b2.setPaymentMethod("UPI");
            b2.setStatus("Confirmed");
            bookingRepository.save(b2);
        }

        // 2. Seed Community Posts
        if (communityPostRepository.count() == 0) {
            CommunityPost post1 = new CommunityPost();
            post1.setAuthor("dr.wilson@example.com");
            post1.setContent("Welcome to our community! Please remember to share experiences but do not provide official medical advice.");
            post1.setTags(new ArrayList<>(List.of("Guidelines", "Welcome")));
            post1.setUpvotes(15);
            post1.setReplies(new ArrayList<>(List.of("Thank you Doctor, glad to be here!")));
            communityPostRepository.save(post1);

            CommunityPost post2 = new CommunityPost();
            post2.setAuthor("patientA@example.com");
            post2.setContent("What are some natural ways to improve sleep quality besides taking supplements?");
            post2.setTags(new ArrayList<>(List.of("Sleep", "NaturalHealing")));
            post2.setUpvotes(8);
            post2.setReplies(new ArrayList<>(List.of("Herbal chamomile tea and dark room meditation works wonders.")));
            communityPostRepository.save(post2);

            System.out.println(">>> Seeded default community posts.");
        }

        // Seed Reviews
        if (reviewRepository.count() == 0) {
            Review r1 = new Review();
            r1.setUserEmail("demo@example.com");
            r1.setProductName("Organic Calm Sleep Tea");
            r1.setRating(5);
            r1.setHeadline("Truly soothing and effective");
            r1.setReviewText("Helped me fall asleep within 20 minutes without any morning grogginess. High quality organic herbs.");
            r1.setTags("Great Taste, Effective");
            reviewRepository.save(r1);
        }

        // 3. Seed Medical History
        if (medicalHistoryRepository.findByUserEmail("demo@example.com").isEmpty()) {
            MedicalHistory history = createSampleHistory("demo@example.com");
            medicalHistoryRepository.save(history);
            System.out.println(">>> Seeded default medical history for demo@example.com.");
        }

        if (medicalHistoryRepository.findByUserEmail("swethavel2006@gmail.com").isEmpty()) {
            MedicalHistory history = createSampleHistory("swethavel2006@gmail.com");
            medicalHistoryRepository.save(history);
            System.out.println(">>> Seeded default medical history for swethavel2006@gmail.com.");
        }
    }

    private MedicalHistory createSampleHistory(String email) {
        MedicalHistory history = new MedicalHistory();
        history.setUserEmail(email);

        // Medications
        List<MedicalHistory.Medication> meds = new ArrayList<>();
        MedicalHistory.Medication med1 = new MedicalHistory.Medication();
        med1.setName("Lisinopril");
        med1.setDosage("10mg");
        med1.setFrequency("Once Daily");
        med1.setSource("OpenFDA");
        meds.add(med1);

        MedicalHistory.Medication med2 = new MedicalHistory.Medication();
        med2.setName("Metformin");
        med2.setDosage("500mg");
        med2.setFrequency("Twice Daily");
        med2.setSource("Manual");
        meds.add(med2);

        MedicalHistory.Medication med3 = new MedicalHistory.Medication();
        med3.setName("Atorvastatin");
        med3.setDosage("20mg");
        med3.setFrequency("Nightly");
        med3.setSource("WHO Sync");
        meds.add(med3);
        history.setMedications(meds);

        // Diagnoses
        List<MedicalHistory.Diagnosis> diagnoses = new ArrayList<>();
        MedicalHistory.Diagnosis diag1 = new MedicalHistory.Diagnosis();
        diag1.setName("Hypertension");
        diag1.setYear("2018");
        diag1.setNotes("Managed with medication & lifestyle.");
        diagnoses.add(diag1);

        MedicalHistory.Diagnosis diag2 = new MedicalHistory.Diagnosis();
        diag2.setName("Type 2 Diabetes");
        diag2.setYear("2021");
        diag2.setNotes("Monitoring glucose daily.");
        diagnoses.add(diag2);

        MedicalHistory.Diagnosis diag3 = new MedicalHistory.Diagnosis();
        diag3.setName("Seasonal Asthma");
        diag3.setYear("2010");
        diag3.setNotes("Mild, flares up in spring.");
        diagnoses.add(diag3);
        history.setDiagnoses(diagnoses);

        // Surgeries
        List<MedicalHistory.Surgery> surgeries = new ArrayList<>();
        MedicalHistory.Surgery surg1 = new MedicalHistory.Surgery();
        surg1.setName("Appendectomy");
        surg1.setDate("August 14, 2015");
        surg1.setNotes("Laparoscopic procedure. No complications.");
        surgeries.add(surg1);

        MedicalHistory.Surgery surg2 = new MedicalHistory.Surgery();
        surg2.setDate("March 02, 2019");
        surg2.setName("ACL Reconstruction");
        surg2.setNotes("Left knee, hamstring graft. Completed 6 months PT.");
        surgeries.add(surg2);
        history.setSurgeries(surgeries);

        // Allergies
        List<MedicalHistory.Allergy> allergies = new ArrayList<>();
        MedicalHistory.Allergy all1 = new MedicalHistory.Allergy();
        all1.setName("Penicillin");
        all1.setSeverity("High Severity");
        all1.setReaction("Reaction: Anaphylaxis");
        allergies.add(all1);

        MedicalHistory.Allergy all2 = new MedicalHistory.Allergy();
        all2.setName("Peanuts");
        all2.setSeverity("Medium Severity");
        all2.setReaction("Reaction: Hives / Swelling");
        allergies.add(all2);
        history.setAllergies(allergies);

        // Family History
        List<MedicalHistory.FamilyHistoryItem> fam = new ArrayList<>();
        MedicalHistory.FamilyHistoryItem f1 = new MedicalHistory.FamilyHistoryItem();
        f1.setRelation("Father");
        f1.setCondition("Cardiac Disease");
        f1.setOnsetAge("onset age 55");
        fam.add(f1);

        MedicalHistory.FamilyHistoryItem f2 = new MedicalHistory.FamilyHistoryItem();
        f2.setRelation("Mother");
        f2.setCondition("Type 2 Diabetes");
        f2.setOnsetAge("onset age 62");
        fam.add(f2);
        history.setFamilyHistory(fam);

        return history;
    }
}
