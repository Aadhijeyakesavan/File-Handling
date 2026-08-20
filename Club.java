import java.util.*;

class Club {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Set<String> members=new HashSet<>();

        while(true) {
            System.out.println("\n1.Add 2.Remove 3.Search 4.Display 5.Count 6.Exit");
            System.out.print("Enter choice: ");
            int ch=sc.nextInt();

            if(ch==1) {
                System.out.print("Enter name: ");
                String n=sc.next();
                if(members.add(n)) System.out.println("Member added");
                else System.out.println("Member already exists");
            }
            else if(ch==2) {
                System.out.print("Enter name: ");
                String n=sc.next();
                if(members.remove(n)) System.out.println("Member removed");
                else System.out.println("Member not found");
            }
            else if(ch==3) {
                System.out.print("Enter name: ");
                String n=sc.next();
                System.out.println(members.contains(n) ? "Member found" : "Member not found");
            }
            else if(ch==4) {
                System.out.println(members);
            }
            else if(ch==5) {
                System.out.println("Total members = "+members.size());
            }
            else break;
        }
    }
}