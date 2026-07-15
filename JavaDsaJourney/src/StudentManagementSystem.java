//Mission 50Lpa
// Make a student management system ....
import java.util.Scanner;
public class StudentManagementSystem {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int[] rollNo = new int[100];
        String[] name = new String[100];
        int[] age = new int[100];
        String[] branch = new String[100];
        int[] marks = new int[100];
        int count = 0;
        while (true) {
            System.out.println("\n====Student Management System====");
            System.out.println("1. Add Student");
            System.out.println("2. View Student");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Show Topper");
            System.out.println("7. Exit");

            System.out.println("Enter Your Choice:");
            int choice = sc.nextInt();
            switch (choice) {
                case 1: {
                    // ========ADD STUDENT=========
                    System.out.println("Add Student");

                    System.out.println("Enter Roll Number:");
                    int newRollno = sc.nextInt();
                    boolean isDuplicate = false;
                    // Duplicate Check loop
                    for (int i = 0; i < count; i++) {
                        if (newRollno == rollNo[i]) {
                            isDuplicate = true;
                            break;
                        }
                    }
                    if (isDuplicate) {
                        System.out.println("Roll number Already Exist");
                    } else {
                        rollNo[count]=newRollno;
                        sc.nextLine();
                        System.out.println("Enter your Name:");
                        name[count] = sc.nextLine();
                        System.out.println("Enter the age:");
                        age[count] = sc.nextInt();
                        sc.nextLine();
                        System.out.println("Enter the branch:");
                        branch[count] = sc.nextLine();
                        System.out.println("Enter Your Marks:");
                        marks[count] = sc.nextInt();
                        count++;
                        System.out.println("Student Added Successfully");
                    }
                    break;

                }
                case 2:
                {
                    // View Students
                    for(int i=0;i<count;i++)
                    {
                        System.out.println(i+1+" Student Details");
                        System.out.println("-------------xxx----------------");
                        System.out.println("Roll No : " + rollNo[i]);
                        System.out.println("Name : " + name[i]);
                        System.out.println("Age : " + age[i]);
                        System.out.println("Branch : " + branch[i]);
                        System.out.println("Marks : " + marks[i]);
                    }
                    break;
                }
                case 3:
                {
                    //Search a Student
                    System.out.println("Enter the roll number of the student:");
                    int searchRoll= sc.nextInt();
                    boolean found=false;
                    for(int i=0;i<count;i++)
                    {
                        if(searchRoll==rollNo[i])
                        {
                            found=true;
                            System.out.println("Student is Found!!!!");
                            System.out.println("Roll No : " + rollNo[i]);
                            System.out.println("Name : " + name[i]);
                            System.out.println("Age : " + age[i]);
                            System.out.println("Branch : " + branch[i]);
                            System.out.println("Marks : " + marks[i]);
                            break;
                        }
                    }
                    if(found==false)
                    {
                        System.out.println("Student Not Found!!");
                    }
                    break;
                }
                case 4:
                {
                    // Update Student Details
                    System.out.println("Enter the roll number of the student:");
                    int searchRoll= sc.nextInt();
                    boolean found=false;
                    for(int i=0;i<count;i++)
                    {
                        if (searchRoll==rollNo[i]){
                            found=true;
                            System.out.println("Student Found!!");
                            System.out.println("1.Update Name:");
                            System.out.println("2.Update Age:");
                            System.out.println("3.Update branch");
                            System.out.println("4.Update marks:");
                            System.out.println("Enter your choice:");
                            int choiceForupdate=sc.nextInt();

                            switch (choiceForupdate){
                                case 1:
                                {
                                    // Update Name:
                                    sc.nextLine();
                                    System.out.println("Enter the new updated name:");
                                    String newupdateName=sc.nextLine();
                                    name[i]=newupdateName;
                                    System.out.println("Name Added Successfully!!");
                                    break;
                                }
                                case 2:
                                {
                                    // update Age
                                    System.out.println("Enter the new age:");
                                    int newupdateAge=sc.nextInt();
                                    age[i]=newupdateAge;
                                    System.out.println("Age added Successfully!!");
                                    break;
                                }
                                case 3:
                                {
                                    // update branch
                                    sc.nextLine();
                                    System.out.println("Enter the new branch:");
                                    String newupdateBranch=sc.nextLine();
                                    branch[i]=newupdateBranch;
                                    System.out.println("Branch added Successfully!!");
                                    break;
                                }
                                case 4:
                                {
                                    // update marks
                                    System.out.println("Enter the new marks:");
                                    int newupdatemarks=sc.nextInt();
                                    marks[i]=newupdatemarks;
                                    System.out.println("Marks added Successfully!!");
                                    break;
                                }
                                default:
                                {
                                    System.out.println("Wrong Choice");
                                }

                            }
                        }
                    }
                    if(found == false)
                    {
                        System.out.println("Student Not Found");
                    }
                    break;
                }
                case 5:
                {
                    //Delete a student record//
                    System.out.println("Enter the Deleted roll number:");
                    int deletedRoll=sc.nextInt();
                    boolean found=false;
                    for(int i=0;i<count;i++){
                        if(deletedRoll==rollNo[i])
                        {
                            found=true;
                            //Lefty Shifty😂😂
                            for(int j=i;j<count-1;j++)
                            {
                                rollNo[j] = rollNo[j + 1];
                                name[j] = name[j + 1];
                                age[j] = age[j + 1];
                                branch[j] = branch[j + 1];
                                marks[j] = marks[j + 1];
                            }
                            count--;
                            System.out.println("Student Deleted Successfully!!!");
                            break;
                        }
                    }
                    if(found==false)
                    {
                        System.out.println("Entered roll number is not present in the data.");
                    }
                        break;
                }
                case 6:
                {
                    // Show Topper

                    if(count == 0)
                    {
                        System.out.println("No Student Found!");
                    }
                    else
                    {
                        int maxMarks = marks[0];
                        int topperIndex = 0;

                        for(int i = 1; i < count; i++)
                        {
                            if(marks[i] > maxMarks)
                            {
                                maxMarks = marks[i];
                                topperIndex = i;
                            }
                        }

                        System.out.println("\n===== TOPPER DETAILS =====");
                        System.out.println("Roll No : " + rollNo[topperIndex]);
                        System.out.println("Name : " + name[topperIndex]);
                        System.out.println("Age : " + age[topperIndex]);
                        System.out.println("Branch : " + branch[topperIndex]);
                        System.out.println("Marks : " + marks[topperIndex]);
                    }

                    break;
                }

                case 7:
                {
                    System.out.println("Thank you!!");
                    return;
                }
                default:
                {
                    System.out.println("Invalid Choice");
                }
            }
        }
    }
}
