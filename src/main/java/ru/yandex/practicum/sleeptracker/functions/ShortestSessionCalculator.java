package ru.yandex.practicum.sleeptracker.functions;

import ru.yandex.practicum.sleeptracker.SleepAnalysisResult;
import ru.yandex.practicum.sleeptracker.SleepingSession;

import java.util.List;
import java.util.function.Function;

public class ShortestSessionCalculator implements Function<List<SleepingSession>, SleepAnalysisResult> {

    private static final String DESCRIPTION = "Самая короткая сессия сна (в минутах): ";
    private static final long DEFAULT_MIN_SESSIONS = 0;

    @Override
    public SleepAnalysisResult apply(List<SleepingSession> list) {
        long result = list.stream()
                .mapToLong(session -> session.getDuration().toMinutes())
                .min()
                .orElse(DEFAULT_MIN_SESSIONS);

        return new SleepAnalysisResult(DESCRIPTION, result);
    }
}
