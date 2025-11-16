import java.util.ArrayList;
import java.util.List;

interface CanNotify {}

@FunctionalInterface
interface NotifSvc 
{
    void send(String msg);
}
class EmailSvc implements NotifSvc, CanNotify {
    @Override
    public void send(String msg) {
        System.out.println("Email sent: " + msg);
    }
}

class SmsSvc implements NotifSvc, CanNotify {
    @Override
    public void send(String msg) {
        System.out.println("SMS sent: " + msg);
    }
}

class PushSvc implements NotifSvc, CanNotify {
    @Override
    public void send(String msg) {
        System.out.println("Push Notification: " + msg);
    }
}
        
class NotifMgr {
    private List<NotifSvc> svcs = new ArrayList<>();

    public void addSvc(NotifSvc svc) {
        if (svc instanceof CanNotify) {
            svcs.add(svc);
        } else {
            System.out.println("Service cannot be registered!");
        }
    }

    public void sendToAll(String msg) {
        svcs.forEach(svc -> svc.send(msg));
    }
}

public class AlertSystem {
    public static void main(String[] args) {
        NotifMgr mgr = new NotifMgr();

        mgr.addSvc(new EmailSvc());
        mgr.addSvc(new SmsSvc());
        mgr.addSvc(new PushSvc());

        mgr.sendToAll("Event Reminder: Tomorrow at 10 AM!");
        System.out.println("\n\n");
        System.out.println("24CE095_Deep Pathak");
    }
}
