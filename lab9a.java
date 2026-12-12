import java.util.*;
class lab9a {
    public static void main(String[] args) {
        LinkedList<String> route = new LinkedList<>();
        Scanner sc = new Scanner(System.in);
        int ch;
        System.out.println("1.Add First 2.Add Last 3.Add at Position");
        System.out.println("4.Remove by Name 5.Remove by Position");
        System.out.println("6.Search 7.Display 8.Exit");
        do {
            System.out.print("\nEnter choice: ");
            ch = sc.nextInt();
            switch(ch) {
                case 1:
                    System.out.print("Enter stop: ");
                    route.addFirst(sc.next());
                    System.out.println("Stop added at beginning.");
                    break;
                case 2:
                    System.out.print("Enter stop: ");
                    route.addLast(sc.next());
                    System.out.println("Stop added at end.");
                    break;
                case 3:
                    System.out.print("Enter position: ");
                    int pos = sc.nextInt();
                    System.out.print("Enter stop: ");
                    String stop = sc.next();
                    if (pos >= 1 && pos <= route.size() + 1) {
                        route.add(pos - 1, stop);
                        System.out.println("Stop added at position " + pos);
                    } else
                        System.out.println("Invalid position.");
                    break;
                case 4:
                    System.out.print("Enter stop to remove: ");

                    if (route.remove(sc.next()))
                        System.out.println("Stop removed.");
                    else    
                        System.out.println("Stop not found.");
                    break;
                case 5:
                    System.out.print("Enter position: ");
                    int p = sc.nextInt();
                    if (p >= 1 && p <= route.size())
                        System.out.println(route.remove(p - 1) + " removed.");
                    else
                        System.out.println("Invalid position.");
                    break;
                case 6:
                    System.out.print("Enter stop to search: ");
                    int idx = route.indexOf(sc.next());
                    if (idx != -1)
                        System.out.println("Stop found at position " + (idx + 1));
                    else
                        System.out.println("Stop not found.");
                    break;
                case 7:
                    if (route.isEmpty())
                        System.out.println("Route is empty.");
                    else
                        System.out.println(route);
                    break;
        
            }
        } while (ch != 8);
    }
}