import java.util.*;

class Bully {
    static int n;
    static int[] processes;
    static int coordinator;

    static void election(int initiator) {
        System.out.println("Process " + initiator + " starts election");

        for (int i = initiator + 1; i < n; i++) {
            if (processes[i] == 1) {
                System.out.println("Process " + i + " responds");
                election(i);
                return;
            }
        }

        coordinator = initiator;
        System.out.println("Process " + coordinator + " becomes coordinator");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of processes: ");
        n = sc.nextInt();

        processes = new int[n];

        for (int i = 0; i < n; i++) {
            processes[i] = 1;
        }

        System.out.print("Enter process to fail: ");
        int fail = sc.nextInt();
        processes[fail] = 0;

        System.out.print("Enter initiator: ");
        int initiator = sc.nextInt();

        election(initiator);
    }
}
