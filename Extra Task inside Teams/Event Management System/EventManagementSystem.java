import java.util.*;
class Event 
{
    protected String eventId;
    protected String eventName;
    protected String date;
    protected String venue;

    public Event(String eventId, String eventName, String date, String venue) 
    {
        this.eventId = eventId;
        this.eventName = eventName;
        this.date = date;
        this.venue = venue;
    }
    public void displayEventDetails() 
    {
        System.out.println("Event ID: " + eventId);
        System.out.println("Event Name: " + eventName);
        System.out.println("Date: " + date);
        System.out.println("Venue: " + venue);
    }
}
interface Registrable 
{
    void registerParticipant(String name);
    void showParticipants();
}
class CodingEvent extends Event implements Registrable 
{
    private int maxTeamSize;
    private List<String> participants = new ArrayList<>();
    public CodingEvent(String eventId, String eventName, String date, String venue, int maxTeamSize) 
    {
        super(eventId, eventName, date, venue);
        this.maxTeamSize = maxTeamSize;
    }
    @Override
    public void displayEventDetails() 
    {
        super.displayEventDetails();
        System.out.println("Max Team Size: " + maxTeamSize);
    }
    @Override
    public void registerParticipant(String name) 
    {
       if(participants.size()>=maxTeamSize)
        {
            System.out.println("Registration full for Coding Event!");
        }
    }
    @Override
    public void showParticipants() 
    {
        System.out.println("Participants in Coding Event: " + participants);
    }
}
class RoboticsEvent extends Event implements Registrable {
    private int duration; 
    private List<String> participants = new ArrayList<>();

    public RoboticsEvent(String eventId, String eventName, String date, String venue, int duration) 
    {
        super(eventId, eventName, date, venue);
        this.duration = duration;
    }
    @Override
    public void displayEventDetails() 
    {
        super.displayEventDetails();
        System.out.println("Duration: " + duration + " hours");
    }
    @Override
    public void registerParticipant(String name) 
    {
        participants.add(name);
        System.out.println(name + " registered successfully in Robotics Event.");
    }
    @Override
    public void showParticipants() 
    {
        System.out.println("Participants in Robotics Event: " + participants);
    }
}
class HackathonEvent extends Event implements Registrable {
    private String theme;
    private List<String> participants = new ArrayList<>();

    public HackathonEvent(String eventId, String eventName, String date, String venue, String theme) 
    {
        super(eventId, eventName, date, venue);
        this.theme = theme;
    }
    @Override
    public void displayEventDetails() 
    {
        super.displayEventDetails();
        System.out.println("Theme: " + theme);
    }
    @Override
    public void registerParticipant(String name) 
    {
        participants.add(name);
        System.out.println(name + " registered successfully in Hackathon Event.");
    }
    @Override
    public void showParticipants() 
    {
        System.out.println("Participants in Hackathon Event: " + participants);
    }
}
public class EventManagementSystem 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        Event e1 = new CodingEvent("1", "Coding Competition", "10-09-2025", "Lab 1", 3);
        Event e2 = new RoboticsEvent("2", "Robotics Challenge", "11-09-2025", "Hall A", 5);
        Event e3 = new HackathonEvent("3", "Hackathon", "12-09-2025", "Auditorium", "AI for Social Good");
        List<Event> events = Arrays.asList(e1, e2, e3);

        for (Event e : events) 
        {
            System.out.println("\n--- Register Participants for " + e.eventName + " ---");
            Registrable reg = (Registrable) e;

            System.out.print("How many participants to register? ");
            int n = sc.nextInt();
            sc.nextLine(); 

            for (int i = 0; i < n; i++) {
                System.out.print("Enter participant name: ");
                String name = sc.nextLine();
                reg.registerParticipant(name);
            }
        }
        System.out.println("\n=== Event Details and Participants ===");
        for (Event e : events) {
            e.displayEventDetails();    
            ((Registrable) e).showParticipants();
            System.out.println("-----------------------------------");
        }

        sc.close();
    }
}
