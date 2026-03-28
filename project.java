package exam_management;

import java.util.Scanner;
import java.io.File;

public class project {

    long[] roll = new long[100];
    String[] name = new String[100];
    double[] marks = new double[100];
    int n = 0;
    
    HashNode[] hashTable = new HashNode[5];

    int stack[] = new int[100];
    int top = -1;

    static RevaluationNode head = null;
    static AnswerSheetNode answerHead = null;

    Scanner sc = new Scanner(System.in);
    //--------------FILE READER-----------------
    void loadSectionFromFile(String filename)
    {
        try
        {
            File file = new File(filename);
            Scanner fileSc = new Scanner(file);

            n = 0;

            while (fileSc.hasNextLine())
            {
                String line = fileSc.nextLine();

                String parts[] = line.split(",");

                roll[n] = Long.parseLong(parts[0]);
                name[n] = parts[1];
                marks[n] = Double.parseDouble(parts[2]);

                n++;
            }

            fileSc.close();

            mergeSort(0, n - 1);

            System.out.println("Loaded successfully from " + filename);
        }
        catch (Exception e)
        {
            System.out.println("Error: " + e);
        }
    }

    // ---------------- NEW ----------------
    MarksQueue marksQueue = new MarksQueue(); // queue to store marks after revaluation

    void addStudents() {
        System.out.print("Enter number of students: ");
        n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.println("Enter details of student " + (i + 1));

            System.out.print("Roll No: ");
            roll[i] = sc.nextLong();

            sc.nextLine();

            System.out.print("Name: ");
            name[i] = sc.nextLine();

            System.out.print("Marks: ");
            marks[i] = sc.nextDouble();
        }

        mergeSort(0, n - 1);
        System.out.println("Students automatically sorted by Roll using Merge Sort.");
    }

    void display() {
        if (n == 0) {
            System.out.println("No data found!");
            return;
        }

        System.out.println("Roll\tName\tMarks");

        for (int i = 0; i < n; i++) {
            System.out.println(roll[i] + "\t" + name[i] + "\t" + marks[i]);
        }
    }

    void selectionSortByMarks() {
        for (int i = 0; i < n - 1; i++) {
            int min = i;

            for (int j = i + 1; j < n; j++) {
                if (marks[j] < marks[min]) {
                    min = j;
                }
            }

            double tempMarks = marks[i];
            marks[i] = marks[min];
            marks[min] = tempMarks;

            long tempRoll = roll[i];
            roll[i] = roll[min];
            roll[min] = tempRoll;

            String tempName = name[i];
            name[i] = name[min];
            name[min] = tempName;
        }

        System.out.println("Sorted by Marks using Selection Sort.");
    }

    void mergeSort(int low, int high) {
        if (low < high) {
            int mid = (low + high) / 2;

            mergeSort(low, mid);
            mergeSort(mid + 1, high);
            merge(low, mid, high);
        }
    }

    void merge(int low, int mid, int high) {
        long[] tempRoll = new long[high - low + 1];
        String[] tempName = new String[high - low + 1];
        double[] tempMarks = new double[high - low + 1];

        int i = low, j = mid + 1, k = 0;

        while (i <= mid && j <= high) {
            if (roll[i] <= roll[j]) {
                tempRoll[k] = roll[i];
                tempName[k] = name[i];
                tempMarks[k] = marks[i];
                i++;
            } else {
                tempRoll[k] = roll[j];
                tempName[k] = name[j];
                tempMarks[k] = marks[j];
                j++;
            }
            k++;
        }

        while (i <= mid) {
            tempRoll[k] = roll[i];
            tempName[k] = name[i];
            tempMarks[k] = marks[i];
            i++;
            k++;
        }

        while (j <= high) {
            tempRoll[k] = roll[j];
            tempName[k] = name[j];
            tempMarks[k] = marks[j];
            j++;
            k++;
        }

        for (int x = 0; x < k; x++) {
            roll[low + x] = tempRoll[x];
            name[low + x] = tempName[x];
            marks[low + x] = tempMarks[x];
        }
    }

    void binarySearchByRoll() {
        System.out.print("Enter roll number to search: ");
        long key = sc.nextLong();

        int low = 0, high = n - 1;

        while (low <= high) {
            int mid = (low + high) / 2;

            if (roll[mid] == key) {
                System.out.println("Student Found:");
                System.out.println(roll[mid] + "\t" + name[mid] + "\t" + marks[mid]);
                return;
            }

            if (key < roll[mid])
                high = mid - 1;
            else
                low = mid + 1;
        }

        System.out.println("Roll not found.");
    }

    void linearSearchByMarks() {
        System.out.print("Enter marks to search: ");
        double key = sc.nextDouble();

        boolean found = false;

        for (int i = 0; i < n; i++) {
            if (marks[i] == key) {
                System.out.println("Student Found:");
                System.out.println(roll[i] + "\t" + name[i] + "\t" + marks[i]);
                found = true;
            }
        }

        if (!found)
            System.out.println("Marks not found.");
    }

    // STACK SECTION (Cheating Incidents)
    void push() {
        if (top == 99) {
            System.out.println("Incident record full.");
            return;
        }

        System.out.print("Enter roll number of student involved in cheating: ");
        int value = sc.nextInt();

        top++;
        stack[top] = value;

        System.out.println("Cheating incident recorded.");
    }

    void pop() {
        if (top == -1) {
            System.out.println("No incidents to resolve.");
            return;
        }

        System.out.println("Latest cheating incident resolved for roll: " + stack[top]);
        top--;
    }

    void peek() {
        if (top == -1) {
            System.out.println("No incidents recorded.");
            return;
        }

        System.out.println("Latest cheating incident roll number: " + stack[top]);
    }

    void displayStack() {
        if (top == -1) {
            System.out.println("No cheating incidents recorded.");
            return;
        }

        System.out.println("Cheating Incident Records:");

        for (int i = top; i >= 0; i--) {
            System.out.println(stack[i]);
        }
    }

    // ---------------- REVALUATION ----------------
    void addRevaluation(long roll) {
        boolean exists = false;

        for (int i = 0; i < n; i++) {
            if (this.roll[i] == roll) {
                exists = true;
                break;
            }
        }

        if (!exists) {
            System.out.println("Error: Roll number not found.");
            return;
        }

        RevaluationNode newNode = new RevaluationNode(roll);

        if (head == null)
            head = newNode;
        else {
            RevaluationNode temp = head;
            while (temp.next != null)
                temp = temp.next;
            temp.next = newNode;
        }

        // ---------------- NEW ----------------
        // Enqueue marks after revaluation into queue
        double updatedMarks =  marks[findIndex(roll)] + 5; // simple +5 revaluation
        if (updatedMarks > 100) updatedMarks = 100;
        marksQueue.enqueue(roll, 1, updatedMarks); // subjectCode = 1 for example

        System.out.println("Revaluation request added and marks queued.");
    }

    int findIndex(long rollNo) {
        for (int i = 0; i < n; i++) {
            if (roll[i] == rollNo) return i;
        }
        return -1;
    }

    void displayRevaluation() {
        if (head == null) {
            System.out.println("No Revaluation Requests.");
            return;
        }

        RevaluationNode temp = head;

        while (temp != null) {
            System.out.println("Roll No: " + temp.roll);
            temp = temp.next;
        }
    }
    
    //-------------------HASH--------------------
    int hashFunction(double marks)
    {
        int index = (int)(marks / 10);
        if(index >= 5) index = 4;
        return index;
    }

    void createHashTable()
    {
        for(int i = 0; i < n; i++)
        {
            int index = hashFunction(marks[i]);
            HashNode newNode = new HashNode(roll[i], name[i], marks[i]);

            if(hashTable[index] == null)
            {
                hashTable[index] = newNode;
            }
            else
            {
                HashNode temp = hashTable[index];
                while(temp.next != null)
                    temp = temp.next;

                temp.next = newNode;
            }
        }

        System.out.println("Hash Table Created.");
    }

    void displayHashTable()
    {
        for(int i = 0; i < 5; i++)
        {
            int count = 0;

            System.out.println("\nMarks Range " + (i*10) + "-" + ((i+1)*10));

            HashNode temp = hashTable[i];

            while(temp != null)
            {
                System.out.println("Roll: " + temp.roll +
                                   " Name: " + temp.name +
                                   " Marks: " + temp.marks);
                count++;
                temp = temp.next;
            }

            System.out.println("Total Students: " + count);
        }
    }

    // ---------------- ANSWER SHEETS ----------------
    void addAnswerSheet(long roll, int subjectCode, int marks) {
        AnswerSheetNode newNode = new AnswerSheetNode(roll, subjectCode, marks);

        if (answerHead == null)
            answerHead = newNode;
        else {
            AnswerSheetNode temp = answerHead;
            while (temp.next != null)
                temp = temp.next;
            temp.next = newNode;
        }

        System.out.println("Answer Sheet Record Added.");
    }

    void displayAnswerSheets() {
        if (answerHead == null) {
            System.out.println("No Answer Sheet Records.");
            return;
        }

        AnswerSheetNode temp = answerHead;

        while (temp != null) {
            System.out.println("Roll No: " + temp.roll);
            System.out.println("Subject Code: " + temp.subjectCode);
            System.out.println("Marks: " + temp.marks);
            System.out.println("-------------------");

            temp = temp.next;
        }
    }

    // ---------------- MENU ----------------
    void menu() {
        int choice;

        do {
            System.out.println("\n------ STUDENT EXAMINATION CENTRE ------");
        	
            System.out.println("STUDENT INFO");
            System.out.println("1. Load Students From section");
            System.out.println("2. Add Students");
            System.out.println("3. Display Students");
            System.out.println("\nSORTING AND SEARCHING ");
            System.out.println("4. Sort by Marks");
            System.out.println("5. Search by Roll");
            System.out.println("6. Search by Marks");
            System.out.println("\nMALPRACTICE INCIDENTS");
            System.out.println("7. Record Malpractice Incident");
            System.out.println("8. Resolve Latest Incident");
            System.out.println("9. View Latest Incident");
            System.out.println("10. Display Malpractice Incidents");
            System.out.println("\nANSWER SHEET AND REVALUATION ");
            System.out.println("11. Display Answer Sheets");
            System.out.println("12. Add Revaluation Request");
            System.out.println("13. Display Revaluation Requests");
            System.out.println("14. Display Marks After Revaluation");
            System.out.println("\nSTUDENTS MARKS RANGE");
            System.out.println("15. Create Marks Table");
            System.out.println("16. Display Marks Distribution");
            System.out.println("17. Exit");

            System.out.print("\nEnter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:System.out.print("Enter section number (1-4): ");
                int sec = sc.nextInt();
                loadSectionFromFile("sec" + sec + ".txt");  break;
                case 2: addStudents(); break;
                case 3: display(); break;
                case 4: selectionSortByMarks(); break;
                case 5: binarySearchByRoll(); break;
                case 6: linearSearchByMarks(); break;
                case 7: push(); break;
                case 8: pop(); break;
                case 9: peek(); break;
                case 10: displayStack(); break;
                case 11: displayAnswerSheets(); break;
                case 12:
                    System.out.print("Enter Roll for Revaluation: ");
                    long rr = sc.nextLong();
                    addRevaluation(rr);
                    break;
                case 13: displayRevaluation(); break;
                case 14: marksQueue.display(); break;
       
                case 15: createHashTable(); break;
                case 16: displayHashTable(); break;
               
                case 17: System.out.println("Program Ended."); break;
                
                default: System.out.println("Invalid choice.");
            }

        } while (choice != 17);
    }

    public static void main(String[] args) {
        project obj = new project();
        obj.menu();
    }
}

// ---------------- LINKED LIST NODES ----------------
class RevaluationNode {
    long roll;
    RevaluationNode next;

    RevaluationNode(long roll) {
        this.roll = roll;
        this.next = null;
    }
}

class AnswerSheetNode {
    long roll;
    int subjectCode;
    int marks;
    AnswerSheetNode next;

    AnswerSheetNode(long roll, int subjectCode, int marks) {
        this.roll = roll;
        this.subjectCode = subjectCode;
        this.marks = marks;
        this.next = null;
    }
}

// ---------------- QUEUE FOR MARKS AFTER REVALUATION ----------------
class MarksNode {
    long roll;
    int subjectCode;
    double marks;
    MarksNode next;

    MarksNode(long roll, int subjectCode, double marks) {
        this.roll = roll;
        this.subjectCode = subjectCode;
        this.marks = marks;
        this.next = null;
    }
}

class MarksQueue {
    MarksNode front = null;
    MarksNode rear = null;

    void enqueue(long roll, int subjectCode, double marks) {
        MarksNode newNode = new MarksNode(roll, subjectCode, marks);
        if (rear == null) front = rear = newNode;
        else {
            rear.next = newNode;
            rear = newNode;
        }
    }

    void dequeue() {
        if (front == null) return;
        front = front.next;
        if (front == null) rear = null;
    }

    void display() {
        if (front == null) {
            System.out.println("Queue empty.");
            return;
        }
        System.out.println("Marks Queue (After Revaluation):");
        MarksNode temp = front;
        while (temp != null) {
            System.out.println("Roll: " + temp.roll + ", Subject: " + temp.subjectCode + ", Marks: " + temp.marks);
            temp = temp.next;
        }
    }
}
//------------------------HASH-------------------------------
class HashNode
{
    long roll;
    String name;
    double marks;
    HashNode next;

    HashNode(long roll, String name, double marks)
    {
        this.roll = roll;
        this.name = name;
        this.marks = marks;
        next = null;
    }
}
