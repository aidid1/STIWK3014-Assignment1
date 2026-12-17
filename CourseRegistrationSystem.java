import java.util.*;
import java.util.concurrent.*;
import java.util.stream.*;

/**
 * STIWK3014 Real-Time Programming - Individual Assignment (20%)
 * Title: University Course Registration System using Concurrent Collections and Parallel Streams
 * Name: MUHAMMAD AIDID BIN NAZRI
 * Matric Number: 295554
 */
public class CourseRegistrationSystem {

    public static void main(String[] args) {
        System.out.println("=========================================================================");
        System.out.println("  UNIVERSITY COURSE REGISTRATION SYSTEM");
        System.out.println("  STIWK3014 Real-Time Programming | Individual Assignment");
        System.out.println("  Student: MUHAMMAD AIDID BIN NAZRI");
        System.out.println("  Matric Number: 295554");
        System.out.println("=========================================================================\n");

        // Sample pool of courses offered during the add/drop period
        String[] courseCatalog = {
            "STIWK3014", "STIA1113", "STIA2024", "STID1103", "STIK2044",
            "STIN1013", "STIS3023", "STIW2044", "STQM1203", "STIJ2014"
        };

        // =====================================================================
        // TASK 1: Concurrent List (CopyOnWriteArrayList) - 4 Marks
        // =====================================================================
        System.out.println(">>> TASK 1: CONCURRENT LIST (CopyOnWriteArrayList)");
        System.out.println("-------------------------------------------------------------------------");

        CopyOnWriteArrayList<String> registrationList = new CopyOnWriteArrayList<>();

        // Add at least 50 course registration records (using add())
        for (int i = 1; i <= 55; i++) {
            String studentId = String.format("S%04d", 1000 + i);
            String courseCode = courseCatalog[(i - 1) % courseCatalog.length];
            registrationList.add(studentId + " -> " + courseCode);
        }
        // Add an intentional duplicate registration record to demonstrate List behavior
        registrationList.add("S1001 -> STIWK3014");

        // Display all registration records
        System.out.println("All Registration Records:");
        for (int i = 0; i < registrationList.size(); i++) {
            System.out.println("  [" + i + "] " + registrationList.get(i));
        }

        // Display the total number of registration requests (using size())
        System.out.println("\nTotal number of registration requests: " + registrationList.size());

        // Check whether a specific course exists in the list (using contains())
        String targetRecord = "S1001 -> STIWK3014";
        boolean existsInList = registrationList.contains(targetRecord);
        System.out.println("Does list contain \"" + targetRecord + "\"? " + existsInList);

        // Retrieve and display the registration record at index position 10 (using get())
        System.out.println("Registration record at index 10: " + registrationList.get(10));
        System.out.println();

        // =====================================================================
        // TASK 2: Concurrent Set (ConcurrentHashMap.newKeySet()) - 4 Marks
        // =====================================================================
        System.out.println(">>> TASK 2: CONCURRENT SET (ConcurrentHashMap.newKeySet())");
        System.out.println("-------------------------------------------------------------------------");

        Set<String> courseSet = ConcurrentHashMap.newKeySet();

        // Add course codes into the Set (using add())
        System.out.println("Adding course codes to Concurrent Set...");
        for (String code : courseCatalog) {
            boolean added = courseSet.add(code);
            System.out.println("  add(\"" + code + "\") -> " + added);
        }

        // Attempt to add duplicate course codes
        System.out.println("\nAttempting to add duplicate course codes:");
        System.out.println("  add(\"STIWK3014\") -> " + courseSet.add("STIWK3014"));
        System.out.println("  add(\"STIA1113\")  -> " + courseSet.add("STIA1113"));
        System.out.println("  add(\"STIW2044\")  -> " + courseSet.add("STIW2044"));

        // Display all unique course codes
        System.out.println("\nAll unique course codes (" + courseSet.size() + " total): " + courseSet);

        // Check whether a course code exists (using contains())
        String checkCourse = "STIWK3014";
        System.out.println("Does course set contain \"" + checkCourse + "\"? " + courseSet.contains(checkCourse));

        // Remove one course code (using remove())
        String removeCourse = "STQM1203";
        boolean removed = courseSet.remove(removeCourse);
        System.out.println("Removed \"" + removeCourse + "\"? " + removed);
        System.out.println("Updated unique course codes (" + courseSet.size() + " total): " + courseSet);
        System.out.println();

        // =====================================================================
        // TASK 3: Concurrent Map (ConcurrentHashMap) - 6 Marks
        // =====================================================================
        System.out.println(">>> TASK 3: CONCURRENT MAP (ConcurrentHashMap)");
        System.out.println("-------------------------------------------------------------------------");

        ConcurrentHashMap<String, String> registrationMap = new ConcurrentHashMap<>();

        // Add at least 50 student-course records (using put())
        Random random = new Random(42); // fixed seed for reproducible distribution
        for (int i = 1; i <= 55; i++) {
            String studentId = String.format("28%04d", i);
            String courseCode = courseCatalog[random.nextInt(courseCatalog.length)];
            registrationMap.put(studentId, courseCode);
        }
        System.out.println("Added " + registrationMap.size() + " student-course records into ConcurrentHashMap.");

        // Retrieve the course registered by a specific student (using get())
        String searchStudent = "280005";
        System.out.println("Course registered by student " + searchStudent + ": " + registrationMap.get(searchStudent));

        // Update the course of a student (using replace())
        String updateStudent = "280005";
        String newCourse = "STIWK3014";
        String oldCourse = registrationMap.replace(updateStudent, newCourse);
        System.out.println("Updated student " + updateStudent + " from " + oldCourse + " to " + registrationMap.get(updateStudent));

        // Check whether a student ID exists (using containsKey())
        System.out.println("Does student ID \"280010\" exist? " + registrationMap.containsKey("280010"));
        System.out.println("Does student ID \"999999\" exist? " + registrationMap.containsKey("999999"));

        // Remove a student registration (using remove())
        String dropStudent = "280055";
        String droppedCourse = registrationMap.remove(dropStudent);
        System.out.println("Removed student " + dropStudent + " (was registered in " + droppedCourse + ").");

        // Display all registrations
        System.out.println("\nAll Active Registrations (" + registrationMap.size() + " students):");
        registrationMap.entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .forEach(entry -> System.out.println("  Student ID: " + entry.getKey() + " | Course: " + entry.getValue()));
        System.out.println();

        // =====================================================================
        // TASK 4: Concurrent Queue (ConcurrentLinkedQueue) - 3 Marks
        // =====================================================================
        System.out.println(">>> TASK 4: CONCURRENT QUEUE (ConcurrentLinkedQueue)");
        System.out.println("-------------------------------------------------------------------------");

        ConcurrentLinkedQueue<String> requestQueue = new ConcurrentLinkedQueue<>();

        // Add registration requests into the queue (using offer())
        requestQueue.offer("REQ-01: Student 280001 -> ADD STIWK3014");
        requestQueue.offer("REQ-02: Student 280002 -> DROP STIA1113");
        requestQueue.offer("REQ-03: Student 280003 -> UPDATE to STIW2044");
        requestQueue.offer("REQ-04: Student 280004 -> ADD STIN1013");
        requestQueue.offer("REQ-05: Student 280005 -> ADD STIS3023");

        // Display the first request waiting to be processed (using peek())
        System.out.println("First request waiting (peek): " + requestQueue.peek());

        // Process and remove requests one by one until queue is empty (using poll() and isEmpty())
        System.out.println("\nProcessing registration queue (FIFO order):");
        while (!requestQueue.isEmpty()) {
            String processedRequest = requestQueue.poll();
            System.out.println("  Processed & removed: " + processedRequest);
        }
        System.out.println("All requests processed. Is queue empty? " + requestQueue.isEmpty());
        System.out.println();

        // =====================================================================
        // TASK 5: Parallel Stream Analysis - 3 Marks
        // =====================================================================
        System.out.println(">>> TASK 5: PARALLEL STREAM ANALYSIS");
        System.out.println("-------------------------------------------------------------------------");

        // Display thread names used during processing (using parallelStream() and forEach())
        System.out.println("Threads utilized during parallelStream().forEach():");
        Set<String> threadsUsed = ConcurrentHashMap.newKeySet();
        registrationMap.entrySet().parallelStream().forEach(entry -> {
            threadsUsed.add(Thread.currentThread().getName());
        });
        threadsUsed.forEach(t -> System.out.println("  - " + t));

        // Count the number of students registered for each course (using parallelStream(), filter(), count())
        System.out.println("\nStudent Registration Count per Course:");
        String mostPopularCourse = null;
        long maxCount = -1;

        for (String course : courseCatalog) {
            long count = registrationMap.values()
                    .parallelStream()
                    .filter(c -> c.equals(course))
                    .count();
            System.out.printf("  %-10s : %d students%n", course, count);

            if (count > maxCount) {
                maxCount = count;
                mostPopularCourse = course;
            }
        }

        // Identify the most popular course
        System.out.println("\nMost Popular Course: " + mostPopularCourse + " (" + maxCount + " students)");
        System.out.println("=========================================================================");
    }
}