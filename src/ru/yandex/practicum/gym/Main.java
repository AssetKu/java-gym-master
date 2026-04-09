package ru.yandex.practicum.gym;

public class Main {

    public static void main(String[] args) {

        Timetable timetable = new Timetable();

        // ТРЕНЕРЫ
        Coach shmotkovVV = new Coach("Шмотков", "В.", "В.");
        Coach semenovVK = new Coach("Семёнов", "В.", "К.");
        Coach tihomirovAE = new Coach("Тихомиров", "А.", "Е.");
        Coach beliaevEV = new Coach("Беляев", "Е.", "В.");
        Coach morevEV = new Coach("Морев", "Е.", "В.");
        Coach mironovYB = new Coach("Миронов", "Ю.", "Б.");
        Coach toropovAS = new Coach("Торопов", "А.", "С.");
        Coach strashnayaAS = new Coach("Страшная", "А.", "С.");
        Coach veselovSA = new Coach("Веселов", "С.", "А.");
        Coach volkovaGY = new Coach("Волкова", "Г.", "Ю.");
        Coach uksusovNA = new Coach("Уксусов", "Н.", "А.");
        Coach smirnovNA = new Coach("Смирнов", "Н.", "А.");

        // ГРУППЫ
        Group group1 = new Group("Группа 1", Age.CHILD, 60);
        Group group2 = new Group("Группа 2", Age.CHILD, 60);
        Group group4 = new Group("Группа 4", Age.CHILD, 60);
        Group group8 = new Group("Группа 8", Age.CHILD, 60);
        Group group11 = new Group("Группа 11", Age.CHILD, 60);
        Group group13 = new Group("Группа 13", Age.CHILD, 60);
        Group group15 = new Group("Группа 15", Age.CHILD, 60);
        Group group18 = new Group("Группа 18", Age.CHILD, 60);
        Group group88 = new Group("Группа 88", Age.CHILD, 60);

        // ПОНЕДЕЛЬНИК
        timetable.addNewTrainingSession(
                new TrainingSession(group1, shmotkovVV, DayOfWeek.MONDAY, new TimeOfDay(10, 0)));

        timetable.addNewTrainingSession(
                new TrainingSession(group2, shmotkovVV, DayOfWeek.MONDAY, new TimeOfDay(13, 0)));

        timetable.addNewTrainingSession(
                new TrainingSession(group18, semenovVK, DayOfWeek.MONDAY, new TimeOfDay(14, 0)));

        // СРЕДА
        timetable.addNewTrainingSession(
                new TrainingSession(group1, tihomirovAE, DayOfWeek.WEDNESDAY, new TimeOfDay(10, 0)));

        timetable.addNewTrainingSession(
                new TrainingSession(group2, beliaevEV, DayOfWeek.WEDNESDAY, new TimeOfDay(12, 0)));

        timetable.addNewTrainingSession(
                new TrainingSession(group4, morevEV, DayOfWeek.WEDNESDAY, new TimeOfDay(14, 0)));

        // ПЯТНИЦА
        timetable.addNewTrainingSession(
                new TrainingSession(group11, mironovYB, DayOfWeek.FRIDAY, new TimeOfDay(10, 0)));

        timetable.addNewTrainingSession(
                new TrainingSession(group88, toropovAS, DayOfWeek.FRIDAY, new TimeOfDay(12, 0)));

        timetable.addNewTrainingSession(
                new TrainingSession(group8, strashnayaAS, DayOfWeek.FRIDAY, new TimeOfDay(14, 0)));

        // СУББОТА
        timetable.addNewTrainingSession(
                new TrainingSession(group13, veselovSA, DayOfWeek.SATURDAY, new TimeOfDay(13, 0)));

        timetable.addNewTrainingSession(
                new TrainingSession(group4, volkovaGY, DayOfWeek.SATURDAY, new TimeOfDay(15, 0)));

        // ВОСКРЕСЕНЬЕ
        timetable.addNewTrainingSession(
                new TrainingSession(group15, uksusovNA, DayOfWeek.SUNDAY, new TimeOfDay(13, 0)));

        timetable.addNewTrainingSession(
                new TrainingSession(group15, smirnovNA, DayOfWeek.SUNDAY, new TimeOfDay(15, 0)));

        //  ПРОВЕРКА
        System.out.println("Понедельник:");
        timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY)
                .forEach(ts -> System.out.println(
                        ts.getTimeOfDay().getHours() + ":" +
                                ts.getTimeOfDay().getMinutes() + " " +
                                ts.getGroup().getTitle()
                ));
    }
}