package TaskTracker;

import java.util.ArrayList;
import java.util.HashMap;

public class TaskManager {
    private int nextId = 1;
    private HashMap<Integer, Task> task = new HashMap<>();
    private HashMap<Integer, Epic> epic = new HashMap<>();
    private HashMap<Integer, Subtask> subTask = new HashMap<>();


    private int generateId() {
        return nextId++;
    }

    public Task createTask(String name, String description) {
        int id = generateId();
        Task newTask = new Task(id, name, description, Status.NEW);
        task.put(id, newTask);
        return newTask;
    }


    public Epic createEpic(String name, String description) {
        int id = generateId();
        Epic newEpic = new Epic(id, name, description);
        epic.put(id, newEpic);
        return newEpic;
    }

    public Subtask createSubtask(String name, String description, int epicId) {
        Epic parentEpic = epic.get(epicId);

        if (parentEpic == null) {
            return null;
        }

        int id = generateId();

        Subtask newSubtask = new Subtask(id, name, description, epicId);

        subTask.put(id, newSubtask);
        parentEpic.addSubTask(id);
        updateEpicStatus(epicId);

        return newSubtask;
    }

    private void updateEpicStatus(int epicId){
        Epic currentEpic = epic.get(epicId);

        if (currentEpic == null){
            return;
        }

        if (currentEpic.getSubTaskId().isEmpty()){
            currentEpic.setStatus(Status.NEW);
            return;
        }

        boolean hasNew = false;
        boolean hasDone = false;
        boolean hasInProgress = false;

        for (int subtaskId : currentEpic.getSubTaskId()){
            Subtask subtask = subTask.get(subtaskId);

            if (subtask == null){
                continue;
            }

            switch (subtask.getStatus()){
                case NEW:
                    hasNew = true;
                    break;
                case DONE:
                    hasDone = true;
                    break;
                case IN_PROGRESS:
                    hasInProgress = true;
                    break;
            }
        }
        if (hasInProgress || (hasNew && hasDone)){
            currentEpic.setStatus(Status.IN_PROGRESS);
        } else if (hasDone) {
            currentEpic.setStatus(Status.DONE);
        } else {
            currentEpic.setStatus(Status.NEW);
        }
    }

    public Task getTaskById (int id){
        return task.get(id);
    }

    public Epic getEpicById(int id){
        return epic.get(id);
    }

    public Subtask getSubtaskById(int id){
        return subTask.get(id);
    }

    public ArrayList<Task> getAllTasks(){
        return new ArrayList<>(task.values());
    }
    public ArrayList<Epic> getAllEpics(){
        return new ArrayList<>(epic.values());
    }
    public ArrayList<Subtask> getAllSubtasks(){
        return new ArrayList<>(subTask.values());
    }

    public ArrayList<Subtask> getSubtasksByEpic(int epicId){
        Epic currentEpic = epic.get(epicId);

        if (currentEpic == null){
            return new ArrayList<>();
        }

        ArrayList<Subtask> result = new ArrayList<>();

        for (int subtaskId : currentEpic.getSubTaskId()){
            Subtask subtask = subTask.get(subtaskId);
            if (subtask != null) {
                result.add(subtask);
            }
        }
        return result;
    }

    public void deleteAllTasks(){
        task.clear();
    }
    public void deleteAllEpics(){
        epic.clear();
        subTask.clear();
    }
    public void deleteAllSubtasks() {
        subTask.clear();

        for (Epic e : epic.values()) {
            e.getSubTaskId().clear();
            updateEpicStatus(e.getId());
        }
    }

    public void deleteTaskById(int id){
        task.remove(id);
    }
    public void deleteEpicById(int id){
        Epic currentEpic = epic.get(id);

        if (currentEpic == null){
            return;
        }

        for (int subTaskId: currentEpic.getSubTaskId()){
            subTask.remove(subTaskId);
        }

        epic.remove(id);
    }
    public void deleteSubtaskById(int id){
        Subtask subtask = subTask.get(id);

        if (subtask == null){
            return;
        }

        int epicId = subtask.getEpicId();

        subTask.remove(id);

        Epic parentEpic = epic.get(epicId);
        if (parentEpic != null){
            parentEpic.removeSubTask(id);
            updateEpicStatus(epicId);
        }
    }
}
