import java.util.ArrayList;

class PlanItem {

    protected String title;
    protected int daysUntil;
    protected int estimatedHours;
    protected boolean completed;

    public PlanItem(String title, int daysUntil, int estimatedHours) {
        this.title = title;
        this.daysUntil = daysUntil;
        this.estimatedHours = estimatedHours;
        this.completed = false;
    }

    public String getTitle() {
        return title;
    }

    public int getDaysUntil() {
        return daysUntil;
    }

    public int getEstimatedHours() {
        return estimatedHours;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void markCompleted() {
        completed = true;
    }

    // Default urgency logic
    public boolean isUrgent() {
        return daysUntil <= 2 && !completed;
    }

    // Method to override
    public String getCategory() {
        return "General Plan Item";
    }

    public String toString() {
        return getCategory() +
                " {title='" + title +
                "', daysUntil=" + daysUntil +
                ", estHours=" + estimatedHours +
                ", completed=" + completed + "}";
    }
}



// Assignment
class Assignment extends PlanItem {

    public Assignment(String title, int daysUntil, int estimatedHours) {
        super(title, daysUntil, estimatedHours);
    }

    @Override
    public String getCategory() {
        return "Assignment";
    }
}


// ExamPreparation
class ExamPreparation extends PlanItem {

    public ExamPreparation(String title, int daysUntil, int estimatedHours) {
        super(title, daysUntil, estimatedHours);
    }

    // Exams are urgent if <= 5 days
    @Override
    public boolean isUrgent() {
        return daysUntil <= 5 && !completed;
    }

    @Override
    public String getCategory() {
        return "Exam Preparation";
    }
}


// ClubEvent
class ClubEvent extends PlanItem {

    public ClubEvent(String title, int daysUntil, int estimatedHours) {
        super(title, daysUntil, estimatedHours);
    }

    // Club events are urgent only if today
    @Override
    public boolean isUrgent() {
        return daysUntil == 0 && !completed;
    }

    @Override
    public String getCategory() {
        return "Club Event";
    }
}


//Main:
public class Main {

    public static void main(String[] args) {

        ArrayList<PlanItem> items = new ArrayList<>();

        items.add(new Assignment("OOP Lab", 1, 3));
        items.add(new ExamPreparation("Discrete Math Exam", 4, 6));
        items.add(new ClubEvent("Debate Club Meeting", 0, 2));
        items.add(new Assignment("English Essay", 5, 4));

        System.out.println("ALL PLAN ITEMS");

        for (PlanItem item : items) {
            System.out.println(item);
            if (item.isUrgent()) {
                System.out.println("URGENT");
            }
        }

        //Total remaining hours
        int totalHours = 0;

        for (PlanItem item : items) {
            if (!item.isCompleted()) {
                totalHours += item.getEstimatedHours();
            }
        }

        System.out.println("\nTotal remaining hours: " + totalHours);


        //Find most urgent item
        PlanItem mostUrgent = null;
        int minDays = Integer.MAX_VALUE;

        for (PlanItem item : items) {
            if (!item.isCompleted() && item.getDaysUntil() < minDays) {
                minDays = item.getDaysUntil();
                mostUrgent = item;
            }
        }

        System.out.println("\nMost urgent item:");
        System.out.println(mostUrgent);


        //Mark one item completed
        System.out.println("\nMarking first item completed...");
        items.get(0).markCompleted();

        System.out.println(items.get(0));
        System.out.println("Urgent after completion? " +
                items.get(0).isUrgent());
    }
}