import java.util.Scanner;
interface ISwitch 
{
    void on();
    void off();
    default void showStatus() 
    {
        System.out.println("Device state is now: " + (getState() ? "ON" : "OFF"));
    }
    boolean getState();
}
interface ISched 
{
    void setSched(String tm);
    default void dispSched(String tm) 
    {
        System.out.println("Scheduled for: " + tm);
    }
}
interface ISensor 
{
    void senseMove();
    default void showSenseStat(boolean motion) 
    {
        System.out.println("Motion detected: " + (motion ? "YES" : "NO"));
    }
}
class Bulb implements ISwitch 
{
    private boolean onState = false;

    public void on() 
    {
        onState = true;
        System.out.println("Bulb is ON");
    }

    public void off() 
    {
        onState = false;
        System.out.println("Bulb is OFF");
    }

    public boolean getState() 
    {
        return onState;
    }
}
class AirMover implements ISwitch 
{
    private boolean onState = false;
    public void on() 
    {
        onState = true;
        System.out.println("AirMover is ON");
    }
    public void off() 
    {
        onState = false;
        System.out.println("AirMover is OFF");
    }
    public boolean getState() 
    {
        return onState;
    }
}
class TempCtrl implements ISched, ISensor
{
    public void setSched(String tm) {
        System.out.println("TempCtrl scheduled for " + tm);
    }

    public void senseMove() {
        System.out.println("TempCtrl sensor active!");
    }
}
class Cam implements ISwitch, ISensor {
    private boolean onState = false;

    public void on() {
        onState = true;
        System.out.println("Cam is ON");
    }

    public void off() {
        onState = false;
        System.out.println("Cam is OFF");
    }

    public void senseMove() {
        System.out.println("Cam detected movement!");
    }

    public boolean getState() {
        return onState;
    }
}

public class HomeAutomation {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Smart Home Control System Initialized");

        while (true) {
            System.out.println("\nSelect Device:");
            System.out.println("1. Bulb");
            System.out.println("2. AirMover");
            System.out.println("3. TempCtrl");
            System.out.println("4. Cam");
            System.out.println("5. Exit");

            int ch = in.nextInt();
            in.nextLine(); 

            if (ch == 5) break;

            switch (ch) {
                case 1:
                    ctrlSwitch(new Bulb(), in);
                    break;
                case 2:
                    ctrlSwitch(new AirMover(), in);
                    break;
                case 3:
                    ctrlTemp(new TempCtrl(), in);
                    break;
                case 4:
                    ctrlCam(new Cam(), in);
                    break;
                default:
                    System.out.println("Invalid selection!");
            }
        }

        System.out.println("\nSystem Shutting Down.");
        System.out.println("24CE095_Deep Pathak");
        in.close();
    }

    private static void ctrlSwitch(ISwitch dev, Scanner in) {
        System.out.println("1. Turn ON\n2. Turn OFF");
        int act = in.nextInt();
        in.nextLine();
        if (act == 1) dev.on();
        else if (act == 2) dev.off();
        else System.out.println("Invalid cmd!");
        dev.showStatus();
    }

    private static void ctrlTemp(TempCtrl t, Scanner in) {
        System.out.println("1. Set Schedule\n2. Check Sensor");
        int act = in.nextInt();
        in.nextLine();
        if (act == 1) {
            System.out.print("Enter time (HH:MM): ");
            String tm = in.nextLine();
            t.setSched(tm);
            t.dispSched(tm);
        } else if (act == 2) {
            t.senseMove();
            t.showSenseStat(true);
        } else System.out.println("Invalid cmd!");
    }

    private static void ctrlCam(Cam c, Scanner in) {
        System.out.println("1. Turn ON\n2. Turn OFF\n3. Check Sensor");
        int act = in.nextInt();
        in.nextLine();
        switch(act) {
            case 1: 
                c.on();
                c.showStatus();
                break;
            case 2:
                c.off();
                c.showStatus();
                break;
            case 3:
                c.senseMove();
                c.showSenseStat(true);
                break;
            default:
                System.out.println("Invalid cmd!");
        }
    }
}
