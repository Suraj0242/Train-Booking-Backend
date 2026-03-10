package ticket.booking.entities;

import org.omg.PortableInterceptor.ServerRequestInfo;

import java.util.Date;

public class Ticket {
    private String ticketId;

    private String userId;

    private String source;

    private String destination;

    private Date dateOfTravel;

    private Train train;

    // Default constructor

    public Ticket ()
    {

    }

    //Parameterized Constructor

    public Ticket (String userId , String ticketId , String source , String destination , Date dateOfTravel,Train train)
    {
        this.userId = userId;
        this.ticketId = ticketId;
        this.source = source;
        this.destination = destination;
        this.dateOfTravel  = dateOfTravel ;
        this.train = train;
    }

    //setters

    public  void setUserId()
    {
        this.userId = userId;
    }

    public  void setTicketId ()
    {
        this.ticketId = ticketId;
    }

    public  void setSource ()
    {
        this.source = source;
    }

    public  void setDestination ()
    {
        this.destination = destination;
    }

    public  void setDateOfTravel (){
        this.dateOfTravel = dateOfTravel;
    }
    public  void setTrain ()
    {
        this.train = train;
    }

    // getters

    public  String  getuserId()
    {
        return userId ;
    }

    public  String getTicketId()
    {
        return  ticketId;
    }

    public  String  getSource()
    {
        return source;
    }

    public  String getDestination()
    {
        return destination;
    }

    public Date getDateOfTravel()
    {
        return dateOfTravel;
    }

    public Train getTrain()
    {
        return train;
    }

    public String getTicketInfo(){
        return String.format("Ticket ID: %s belongs to User %s from %s to %s on %s", ticketId, userId, source, destination, dateOfTravel);
    }
}
