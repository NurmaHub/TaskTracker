package TaskTracker;

public class Main {
    public static void main(String[] args) {
        TaskManager manager = new TaskManager();

        Task task1 = manager.createTask("Помыть посуду", "После ужина");
        Task task2 = manager.createTask("Купить продукты", "Молоко, хлеб, яйца");

        Epic epic1 = manager.createEpic("Переезд", "Подготовка к переезду");

        Subtask subtask1 = manager.createSubtask(
                "Упаковать вещи",
                "Коробки и скотч",
                epic1.getId()
        );

        Subtask subtask2 = manager.createSubtask(
                "Заказать грузовик",
                "Газель на утро",
                epic1.getId()
        );

        Epic epic2 = manager.createEpic("Отпуск", "Подготовка к отпуску");

        Subtask subtask3 = manager.createSubtask(
                "Купить билеты",
                "Авиабилеты",
                epic2.getId()
        );
    }
}
