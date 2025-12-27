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

        System.out.println("===== ВСЕ ЗАДАЧИ =====");
        manager.getAllTasks().forEach(System.out::println);

        System.out.println("\n===== ВСЕ ЭПИКИ =====");
        manager.getAllEpics().forEach(System.out::println);

        System.out.println("\n===== ВСЕ САБТАСКИ =====");
        manager.getAllSubtasks().forEach(System.out::println);

        System.out.println("\n===== МЕНЯЕМ СТАТУСЫ =====");

        task1.setStatus(Status.IN_PROGRESS);
        task2.setStatus(Status.DONE);

        subtask1.setStatus(Status.DONE);
        subtask2.setStatus(Status.IN_PROGRESS);

        manager.getEpicById(epic1.getId()).setStatus(Status.IN_PROGRESS);

        System.out.println("\nПосле изменения статусов:");
        manager.getAllEpics().forEach(System.out::println);

        subtask2.setStatus(Status.DONE);
        manager.getEpicById(epic1.getId()).setStatus(Status.DONE);

        System.out.println("\nПосле закрытия всех сабтасков первого эпика:");
        manager.getAllEpics().forEach(System.out::println);

        System.out.println("\n===== УДАЛЕНИЕ =====");

        manager.deleteTaskById(task1.getId());
        manager.deleteEpicById(epic2.getId());

        System.out.println("\nПосле удаления одной задачи и одного эпика:");

        System.out.println("\nЗадачи:");
        manager.getAllTasks().forEach(System.out::println);

        System.out.println("\nЭпики:");
        manager.getAllEpics().forEach(System.out::println);

        System.out.println("\nСабтаски:");
        manager.getAllSubtasks().forEach(System.out::println);
    }
}
