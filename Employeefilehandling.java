import java.util.*;

class Employeefilehandling {
    int id;
    String name, dept;
    double basic;

    Employee(int id, String name, String dept, double basic) {
        this.id=id; this.name=name; this.dept=dept; this.basic=basic;
    }

    double netSalary() {
        return basic + basic*.20 + basic*.10 - basic*.05;
    }

    public String toString() {
        return id+" "+name+" "+dept+" "+basic;
    }
}

class Payroll {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        ArrayList<Employee> list=new ArrayList<>();

        while(true) {
            System.out.println("\n1.Add  2.View  3.Search  4.Update  5.Calculate  6.Delete  7.Exit");
            System.out.print("Enter choice: ");
            int ch=sc.nextInt();

            if(ch==1) {
                System.out.print("ID Name Department Basic: ");
                int id=sc.nextInt();
                String name=sc.next(), dept=sc.next();
                double sal=sc.nextDouble();
                list.add(new Employee(id,name,dept,sal));
                System.out.println("Employee added");
            }
            else if(ch==2) {
                for(Employee e:list) System.out.println(e);
            }
            else if(ch==3) {
                System.out.print("Enter ID: ");
                int id=sc.nextInt();
                for(Employee e:list)
                    if(e.id==id) System.out.println(e);
            }
            else if(ch==4) {
                System.out.print("Enter ID and new salary: ");
                int id=sc.nextInt(); double sal=sc.nextDouble();
                for(Employee e:list) if(e.id==id) e.basic=sal;
                System.out.println("Salary updated");
            }
            else if(ch==5) {
                System.out.print("Enter ID: ");
                int id=sc.nextInt();
                for(Employee e:list)
                    if(e.id==id) System.out.println("Net Salary = "+e.netSalary());
            }
            else if(ch==6) {
                System.out.print("Enter ID: ");
                int id=sc.nextInt();
                list.removeIf(e->e.id==id);
                System.out.println("Employee deleted");
            }
            else break;
        }
    }
}