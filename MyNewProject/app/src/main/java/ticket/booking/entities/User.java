package ticket.booking.entities;

import com.google.common.cache.AbstractCache;

import java.util.Collection;
import java.util.List;

public class User {
    private String name;

    private String password;

    private String hashedPassword;


    private List<Ticket> ticketsbooked;

    private String userId;

//constructor

    public User(String name, String password, String hashedPassword, List<Ticket> ticketsbooked, String userId) {
        this.name = name;
        this.password = password;
        this.hashedPassword = hashedPassword;
        this.ticketsbooked = ticketsbooked;
        this.userId = userId;
    }

//default constructor incase no value is passed

    public User() {
    }

    //getters
    public String getName() {
        return name;
    }


    public String getPassword() {
        return password;
    }

    public String getHashedPassword() {
        return hashedPassword;

    }

    public List<Ticket> getTicketsbooked() {
        return ticketsbooked;
    }
//    public void printTickets(){
//        AbstractCache<Object, Object> ticketsBooked = null;
//        for (int i = 0; i<ticketsBooked.size(); i++){
//            System.out.println(ticketsBooked.get(i).getTicketInfo());
//        }
//    }

    public void printTickets() {
        for (int i = 0; i < ticketsbooked.size(); i++) {
            System.out.println(ticketsbooked.get(i).getTicketInfo());
        }
    }


    public String getUserId() {
        return userId;
    }

    //setters
    public void setName(String name) {
        this.name = name;
    }

    public void setHashedPassword(String hashedPassword) {
        this.hashedPassword = hashedPassword;
    }

    public void setTicketsbooked(List<Ticket> ticketsbooked) {
        this.ticketsbooked = ticketsbooked;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }


}
