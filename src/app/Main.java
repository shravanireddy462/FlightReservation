package app;

import model.Flight;
import model.Reservation;
import service.FlightService;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        List<Flight> flights = Arrays.asList(
                new Flight("F101", "Dallas", LocalDateTime.of(2026,2,2,10,0),5),
                new Flight("F102", "Dallas", LocalDateTime.of(2026,2,2,15,0),3),
                new Flight("F201", "Chicago", LocalDateTime.of(2026,2,3,9,0),10)
        );

        FlightService service = new FlightService(flights);
        Scanner sc = new Scanner(System.in);

        while(true){
            System.out.println("\n1.Search Flights\n2.Book Flight\n3.View My Reservations\n4.Exit");
            int choice = Integer.parseInt(sc.nextLine());

            if(choice==1){
                System.out.print("Enter destination: ");
                String dest = sc.nextLine();

                System.out.print("Enter date (yyyy-mm-dd): ");
                String date = sc.nextLine();

                LocalDateTime dt = LocalDateTime.parse(date+"T00:00:00");
                List<Flight> results = service.searchFlights(dest, dt);

                for(int i=0;i<results.size();i++){
                    System.out.println((i+1)+") "+results.get(i));
                }

                if(results.isEmpty()){
                    System.out.println("No flights found");
                }
            }

            else if(choice==2){
                System.out.print("Your name: ");
                String name = sc.nextLine();

                List<Flight> all = service.getAllFlights();
                for(int i=0;i<all.size();i++){
                    System.out.println((i+1)+") "+all.get(i));
                }

                System.out.print("Choose flight number: ");
                int index = Integer.parseInt(sc.nextLine())-1;

                System.out.print("Seats to book: ");
                int seats = Integer.parseInt(sc.nextLine());

                Reservation r = service.bookFlight(name, all.get(index), seats);

                if(r==null){
                    System.out.println("Booking failed. Not enough seats.");
                }else{
                    System.out.println("Booking success: "+r);
                }
            }

            else if(choice==3){
                System.out.print("Enter your name: ");
                String name = sc.nextLine();

                List<Reservation> my = service.getReservationsForCustomer(name);
                for(Reservation r: my){
                    System.out.println(r);
                }

                if(my.isEmpty()){
                    System.out.println("No reservations found");
                }
            }

            else if(choice==4){
                break;
            }
        }
    }
}
