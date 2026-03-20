package ru.yandex.practicum.sleeptracker.functions;

import ru.yandex.practicum.sleeptracker.SleepAnalysisResult;
import ru.yandex.practicum.sleeptracker.SleepingSession;

import java.util.List;
import java.util.function.Function;

public class LongestSessionCalculator implements Function<List<SleepingSession>, SleepAnalysisResult> {

    private static final String DESCRIPTION = "Самая длинная сессия сна (в минутах): ";
    private static final long DEFAULT_MAX_SESSIONS = 0;

    @Override
    public SleepAnalysisResult apply(List<SleepingSession> list) {
        long result = list.stream()
                .mapToLong(session -> session.getDuration().toMinutes())
                .max()
                .orElse(DEFAULT_MAX_SESSIONS);

        return new SleepAnalysisResult(DESCRIPTION, result);
    }
}
