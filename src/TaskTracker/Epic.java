package TaskTracker;

import java.util.ArrayList;

public class Epic extends Task{
    private ArrayList<Integer> subTaskId = new ArrayList<>();

    public Epic(int id, String name, String description) {
        super(id, name, description, Status.NEW);
    }

    public ArrayList<Integer> getSubTaskId() {
        return subTaskId;
    }

    public void addSubTask(int number){
        subTaskId.add(number);
    }

    public void removeSubTask(int number){
        subTaskId.remove(number);
    }
}
