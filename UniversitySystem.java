public class UniversitySystem {
    public static void main(String[] args) {
        // 1. Create Students and Teachers
        Teacher profSmith = new Teacher("Dr. Smith", "Algorithms", 50000);
        Teacher profJones = new Teacher("Prof. Jones", "Marketing", 45000);
        
        Student alice = new Student("Alice", "2024-001", 15000);
        Student bob = new Student("Bob", "2024-002", 15000);
        Student charlie = new Student("Charlie", "2024-003", 12000);

        // 2. Create Departments
        Department csDept = new Department("Department of Computer Science");
        csDept.add(profSmith);
        csDept.add(alice);
        csDept.add(bob);

        Department bizDept = new Department("Department of Business");
        bizDept.add(profJones);
        bizDept.add(charlie);

        // 3. Create Colleges
        College engineeringCollege = new College("College of Engineering");
        engineeringCollege.add(csDept);

        College mainUniversity = new College("New Era University");
        mainUniversity.add(engineeringCollege);
        mainUniversity.add(bizDept);

        // 4. Display Results
        System.out.println("--- University Hierarchy ---");
        mainUniversity.displayDetails("");

        System.out.println("\n--- Statistics for New Era University ---");
        System.out.println("Total Students: " + mainUniversity.getStudentCount());
        System.out.printf("Total Budget: $%.2f%n", mainUniversity.getBudget());
    }
}