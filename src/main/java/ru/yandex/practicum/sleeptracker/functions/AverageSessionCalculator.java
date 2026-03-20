package ru.yandex.practicum.sleeptracker.functions;

import ru.yandex.practicum.sleeptracker.SleepAnalysisResult;
import ru.yandex.practicum.sleeptracker.SleepingSession;

import java.util.List;
import java.util.function.Function;

public class AverageSessionCalculator implements Function<List<SleepingSession>, SleepAnalysisResult> {

    private static final String DESCRIPTION = "Средняя продолжительность сессии сна (в минутах): ";
    private static final double DEFAULT_AVERAGE_SESSIONS = 0;

    @Override
    public SleepAnalysisResult apply(List<SleepingSession> list) {
        double average = list.stream()
                .mapToLong(session -> session.getDuration().toMinutes())
                .average()
                .orElse(DEFAULT_AVERAGE_SESSIONS);
        String result = String.format("%.1f", average);

        return new SleepAnalysisResult(DESCRIPTION, result);
    }
}
