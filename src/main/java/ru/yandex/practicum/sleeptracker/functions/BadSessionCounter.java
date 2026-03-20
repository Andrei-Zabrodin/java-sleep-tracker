package ru.yandex.practicum.sleeptracker.functions;

import ru.yandex.practicum.sleeptracker.SleepAnalysisResult;
import ru.yandex.practicum.sleeptracker.SleepQuality;
import ru.yandex.practicum.sleeptracker.SleepingSession;

import java.util.List;
import java.util.function.Function;

public class BadSessionCounter implements Function<List<SleepingSession>, SleepAnalysisResult> {

    private static final String DESCRIPTION = "Количество сессий с плохим качеством сна: ";

    @Override
    public SleepAnalysisResult apply(List<SleepingSession> list) {
        int result = list.stream()
                .filter(session -> session.getQuality().equals(SleepQuality.BAD))
                .toList()
                .size();

        return new SleepAnalysisResult(DESCRIPTION, result);
    }
}
