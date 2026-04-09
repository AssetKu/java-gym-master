package ru.yandex.practicum.gym;

import java.util.*;

public class Timetable {

    private final Map<DayOfWeek, NavigableMap<TimeOfDay, List<TrainingSession>>> timetable =
            new HashMap<>();

    public void addNewTrainingSession(TrainingSession trainingSession) {
        timetable
                .computeIfAbsent(trainingSession.getDayOfWeek(), d -> new TreeMap<>())
                .computeIfAbsent(trainingSession.getTimeOfDay(), t -> new ArrayList<>())
                .add(trainingSession);
    }

    /**
     * Все тренировки за день, отсортированные по времени.
     * Сложность получения дня — O(1)
     */
    public List<TrainingSession> getTrainingSessionsForDay(DayOfWeek dayOfWeek) {
        NavigableMap<TimeOfDay, List<TrainingSession>> dayMap = timetable.get(dayOfWeek);
        if (dayMap == null) {
            return Collections.emptyList();
        }

        List<TrainingSession> result = new ArrayList<>();
        for (List<TrainingSession> sessions : dayMap.values()) {
            result.addAll(sessions);
        }
        return result;
    }

    /**
     * Все тренировки за день и конкретное время
     * TreeMap.get → O(log n)
     */
    public List<TrainingSession> getTrainingSessionsForDayAndTime(
            DayOfWeek dayOfWeek, TimeOfDay timeOfDay) {

        NavigableMap<TimeOfDay, List<TrainingSession>> dayMap = timetable.get(dayOfWeek);
        if (dayMap == null) {
            return Collections.emptyList();
        }

        return dayMap.getOrDefault(timeOfDay, Collections.emptyList());
    }

    /**
     * Количество тренировок по тренерам в неделю
     */
    public List<CounterOfTrainings> getCountByCoaches() {
        Map<Coach, Integer> counters = new HashMap<>();

        for (NavigableMap<TimeOfDay, List<TrainingSession>> day : timetable.values()) {
            for (List<TrainingSession> sessions : day.values()) {
                for (TrainingSession session : sessions) {
                    counters.merge(session.getCoach(), 1, Integer::sum);
                }
            }
        }

        List<CounterOfTrainings> result = new ArrayList<>();
        for (Map.Entry<Coach, Integer> entry : counters.entrySet()) {
            result.add(new CounterOfTrainings(entry.getKey(), entry.getValue()));
        }

        result.sort((a, b) -> Integer.compare(b.getCount(), a.getCount()));
        return result;
    }
}