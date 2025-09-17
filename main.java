import java.util.*;

class Employee {
    private int id;
    private String name;
    private double salary;
    private String department;

    Employee(int id, String name, double salary, String department) {
        this.id = id;
        this.name = name;
        this.salary = salary;
        this.department = department;
    }

    int getId() {
        return id;
    }

    String getName() {
        return name;
    }

    double getSalary() {
        return salary;
    }

    String getDepartment() {
        return department;
    }

    void setId(int newId) {
        this.id = newId;
    }

    void setname(String newName) {
        this.name = newName;
    }

    void setsalary(double newSalary) {
        this.salary = newSalary;
    }

    void setdepartment(String newdepartment) {
        this.department = newdepartment;
    }
}

class Company {
    ArrayList<Employee> obj = new ArrayList<Employee>();

    void AddEmployee(Employee emp) {
        obj.add(emp);
    }

    void ShowEmployee() {
        for (Employee obj1 : obj) {
            System.out.println(
                    "ID: " + obj1.getId() +
                            ", Name: " + obj1.getName() +
                            ", Salary: " + obj1.getSalary() +
                            ", Department: " + obj1.getDepartment());
        }
    }

    void SearchId() {
        int searchid;
        Scanner sc = new Scanner(System.in);
        searchid = sc.nextInt();
        for (Employee e : obj) {
            if (e.getId() == searchid) {
                System.out.println("id found:" + +e.getId() + " " + "Name:" + e.getName());
            }
        }
    }

    void DeleteId() {
    
        Scanner sc = new Scanner(System.in);
          int deleteid = sc.nextInt();
          Employee Removeid=null;
        for (Employee EmpDel : obj) {
            if (EmpDel.getId() == deleteid) {
            Removeid=EmpDel;
            }
        }
         obj.remove(Removeid);
                System.out.println("Id " + Removeid.getId() + "is Deleted");
    }

    void UpdateId() {
        int id;
        int newid;
        Scanner sc = new Scanner(System.in);
        System.err.println("enter the  old id:");
        id = sc.nextInt();
        for (Employee e : obj) {
            if (e.getId() == id) {
                Scanner ss = new Scanner(System.in);
                System.out.println("enter new id:");
                newid = sc.nextInt();
                e.setId(newid);
            }
        }
    }
}

public class main {
    public static void main(String[] args) {
        Company c = new Company();
        Scanner sc = new Scanner(System.in);
        c.AddEmployee(new Employee(101, "Alice Johnson", 50000, "HR"));
        c.AddEmployee(new Employee(102, "Bob Smith", 55000, "Finance"));
        c.AddEmployee(new Employee(103, "Charlie Brown", 60000, "IT"));
        c.AddEmployee(new Employee(104, "Diana Prince", 65000, "Marketing"));
        c.AddEmployee(new Employee(105, "Ethan Hunt", 70000, "Operations"));
        c.AddEmployee(new Employee(106, "Fiona Gallagher", 52000, "HR"));
        c.AddEmployee(new Employee(107, "George Clooney", 58000, "Finance"));
        c.AddEmployee(new Employee(108, "Hannah Montana", 61000, "IT"));
        c.AddEmployee(new Employee(109, "Ian Somerhalder", 64000, "Marketing"));
        c.AddEmployee(new Employee(110, "Jessica Alba", 69000, "Operations"));
        c.AddEmployee(new Employee(111, "Kevin Hart", 53000, "HR"));
        c.AddEmployee(new Employee(112, "Laura Linney", 57000, "Finance"));
        c.AddEmployee(new Employee(113, "Michael Jordan", 62000, "IT"));
        c.AddEmployee(new Employee(114, "Natalie Portman", 66000, "Marketing"));
        c.AddEmployee(new Employee(115, "Oscar Isaac", 71000, "Operations"));
        c.AddEmployee(new Employee(116, "Penelope Cruz", 54000, "HR"));
        c.AddEmployee(new Employee(117, "Quentin Tarantino", 59000, "Finance"));
        c.AddEmployee(new Employee(118, "Rachel McAdams", 63000, "IT"));
        c.AddEmployee(new Employee(119, "Samuel Jackson", 67000, "Marketing"));
        c.AddEmployee(new Employee(120, "Taylor Swift", 72000, "Operations"));
        c.AddEmployee(new Employee(121, "Uma Thurman", 55000, "HR"));
        c.AddEmployee(new Employee(122, "Vin Diesel", 60000, "Finance"));
        c.AddEmployee(new Employee(123, "Will Smith", 64000, "IT"));
        c.AddEmployee(new Employee(124, "Xander Cage", 68000, "Marketing"));
        c.AddEmployee(new Employee(125, "Yara Shahidi", 73000, "Operations"));
        c.AddEmployee(new Employee(126, "Zoe Saldana", 56000, "HR"));
        c.AddEmployee(new Employee(127, "Adam Driver", 61000, "Finance"));
        c.AddEmployee(new Employee(128, "Blake Lively", 65000, "IT"));
        c.AddEmployee(new Employee(129, "Chris Evans", 69000, "Marketing"));
        c.AddEmployee(new Employee(130, "Dwayne Johnson", 74000, "Operations"));
        int opt = 0;
        while (opt != 999) {

            System.out.println("\n=== Main Menu ===");
            System.out.println("1. Add Employee");
            System.out.println("2. Show Employees");
            System.out.println("3. Search Employee by ID");
            System.out.println("4. Delete Employee by ID");
            System.out.println("5. Update Employee ID");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            opt = sc.nextInt();
            switch (opt) {
                case 1:
                    System.out.println("Enter id of employee");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Enter name of employee:");
                    String name = sc.nextLine();
                    System.out.println("Enter his salary:");
                    double salary = sc.nextDouble();
                   
                    sc.nextLine();
                    System.out.println("Enter his department");
                    String department = sc.nextLine();
                    
                    System.out.println("Employee details added");
                    c.AddEmployee(new Employee(id, name, salary, department));
                    break;
                case 2:
                    System.out.println("details of employee are");
                    c.ShowEmployee();
                    break;
                case 3:
                    System.out.println("ENTER THE ID TO BE SEARCHED:");
                    c.SearchId();
                    break;
                case 4:
                    System.out.println("enter the id you want to delete:");
                    c.DeleteId();
                    break;
                case 5:
                    c.UpdateId();
                    break;
                case 6:

                    return;
                default:
                    System.err.println("please enter a valid choice");
                    break;
            }
        }

    }

}
