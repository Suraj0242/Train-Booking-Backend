package ticket.booking.services;

import  com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;


import ticket.booking.entities.Train;
import ticket.booking.entities.User;
import ticket.booking.util.UserServiceUtil;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class UserBookingService {

    private ObjectMapper objectMapper = new ObjectMapper();

    private User user;

    private List<User> userList;



    private  static final String USERS_PATH = "app/src/main/resources/localDb/users.json";
//constructior
public UserBookingService(User user1) {
    this.user = user1;
    File usersFile = new File(USERS_PATH);
    try {
        if (usersFile.exists() && usersFile.length() > 0) {
            userList = objectMapper.readValue(usersFile, new TypeReference<List<User>>(){});
        } else {
            // If file doesn't exist, start with an empty list instead of crashing
            userList = new ArrayList<>();
        }
    } catch (IOException e) {
        System.err.println("Could not load user list: " + e.getMessage());
        userList = new ArrayList<>();
    }
}
    public UserBookingService() {
        try {
            File usersFile = new File(USERS_PATH);
            if (usersFile.exists() && usersFile.length() > 0) {
                userList = objectMapper.readValue(usersFile, new TypeReference<List<User>>(){});
            } else {
                userList = new ArrayList<>();
            }
        } catch (IOException e) {
            userList = new ArrayList<>();
        }
    }

    public  Boolean loginUser()
    {
        Optional<User> foundUser = userList.stream().filter(user1 -> {
            return user1.getName().equalsIgnoreCase(user.getName()) && UserServiceUtil.checkPassword(user1.getPassword(),user1.getHashedPassword());
        }).findFirst();
        return  foundUser.isPresent();

    }

        public Boolean signUp(User user1) throws IOException {
            userList.add(user1);
            saveUserListToFile();
            return Boolean.TRUE;
        }
            private void saveUserListToFile () throws IOException{
                File usersFile = new File(USERS_PATH);
                try {
                    objectMapper.writeValue(usersFile, userList);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }

            public void fetchBooking ()
            {
                Optional<User> userFetched = userList.stream().filter(user1 -> {
                    return user1.getName().equals(user.getName()) && UserServiceUtil.checkPassword(user.getPassword(), user1.getHashedPassword());
                }).findFirst();
                if(userFetched.isPresent()){
                    userFetched.get().printTickets();
                }

            }
    public Boolean cancelBooking(String ticketId) throws IOException {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter the ticket id to cancel:");
        ticketId = s.next();

        if (ticketId == null || ticketId.isEmpty()) {
            System.out.println("Ticket ID cannot be null or empty.");
            return Boolean.FALSE;
        }

        final String finalTicketId = ticketId;
        // Remove from the local user object
        boolean removed = user.getTicketsbooked().removeIf(ticket -> ticket.getTicketId().equals(finalTicketId));

        if (removed) {
            // IMPORTANT: Update the user in the list and save to file
            saveUserListToFile();
            System.out.println("Ticket with ID " + ticketId + " has been canceled.");
            return Boolean.TRUE;
        } else {
            System.out.println("No ticket found with ID " + ticketId);
            return Boolean.FALSE;
        }
    }


    public List<Train> getTrains(String source, String destination){
        try{
            TrainService trainService = new TrainService();
            return trainService.searchTrains(source, destination);
        }catch(IOException ex){

        }
        return new ArrayList<>();
    }

    public List<List<Integer>> fetchSeats(Train train){
        return train.getSeats();
    }

    public Boolean bookTrainSeat(Train train, int row, int seat) {
        try{
            TrainService trainService = new TrainService();
            List<List<Integer>> seats = train.getSeats();
            if (row >= 0 && row < seats.size() && seat >= 0 && seat < seats.get(row).size()) {
                if (seats.get(row).get(seat) == 0) {
                    seats.get(row).set(seat, 1);
                    train.setSeats(seats);
                    trainService.addTrain(train);
                    return true; // Booking successful
                } else {
                    return false; // Seat is already booked
                }
            } else {
                return false; // Invalid row or seat index
            }
        }catch (IOException ex){
            return Boolean.FALSE;
        }
    }




}
