package ass2;

import java.util.Scanner;

class CricketPlayer {
    String name;
    int no_of_innings, no_of_times_notout, totalruns;
    double bat_avg;

    // Method to calculate average using static method
    static double avg(int runs, int innings, int notout) {
        return (double) runs / (innings - notout);
    }

    // Static method to sort based on batting average (Descending)
    static void sort(CricketPlayer players[]) {
        for (int i = 0; i < players.length - 1; i++) {
            for (int j = i + 1; j < players.length; j++) {
                if (players[i].bat_avg < players[j].bat_avg) {
                    CricketPlayer temp = players[i];
                    players[i] = players[j];
                    players[j] = temp;
                }
            }
        }
    }

    // Display player details
    void display() {
        System.out.println(name + "\t" + no_of_innings + "\t\t" + no_of_times_notout +
                "\t\t" + totalruns + "\t\t" + String.format("%.2f", bat_avg));
    }
}

public class CricketDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of players: ");
        int n = sc.nextInt();
        sc.nextLine();

        CricketPlayer players[] = new CricketPlayer[n];

        // Accept player details
        for (int i = 0; i < n; i++) {
            players[i] = new CricketPlayer();

            System.out.print("\nEnter Player Name: ");
            players[i].name = sc.nextLine();

            System.out.print("Enter No. of Innings: ");
            players[i].no_of_innings = sc.nextInt();

            System.out.print("Enter No. of Times Not Out: ");
            players[i].no_of_times_notout = sc.nextInt();

            System.out.print("Enter Total Runs: ");
            players[i].totalruns = sc.nextInt();
            sc.nextLine();

            // Calculate batting average
            players[i].bat_avg = CricketPlayer.avg(players[i].totalruns,
                                                  players[i].no_of_innings,
                                                  players[i].no_of_times_notout);
        }

        // Sort players by average
        CricketPlayer.sort(players);

        // Display in sorted form
        System.out.println("\nName\tInnings\tNotOut\tTotalRuns\tAverage");
        System.out.println("-------------------------------------------------------");
        for (CricketPlayer p : players) {
            p.display();
        }

        sc.close();
    }
}
