package ru.yandex.practicum.sleeptracker.functions;

import ru.yandex.practicum.sleeptracker.SleepAnalysisResult;
import ru.yandex.practicum.sleeptracker.SleepingSession;

import java.util.List;
import java.util.function.Function;

public class SessionCounter implements Function<List<SleepingSession>, SleepAnalysisResult> {

    private static final String DESCRIPTION = "Количество сессий сна: ";

    @Override
    public SleepAnalysisResult apply(List<SleepingSession> list) {
        int result = list.size();

        return new SleepAnalysisResult(DESCRIPTION, result);
    }
}
