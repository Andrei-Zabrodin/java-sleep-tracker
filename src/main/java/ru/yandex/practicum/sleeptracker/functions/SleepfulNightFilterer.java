package ru.yandex.practicum.sleeptracker.functions;

import ru.yandex.practicum.sleeptracker.SleepingSession;
import java.time.LocalTime;
import java.util.function.Predicate;

public class SleepfulNightFilterer implements Predicate<SleepingSession> {

    private static final LocalTime NIGHT_END = LocalTime.of(6, 0);

    // Возвращает true, если сессия сна началась в один день, а закончилась на следующий
    // либо началась до конца ночи (время NIGHT_END),
    // т.е. вернёт false для сна, который не захватывает интервал от начала дня до NIGHT_END
    @Override
    public boolean test(SleepingSession session) {
        return session.getStart().toLocalDate().isBefore(session.getEnd().toLocalDate()) ||
                        session.getStart().toLocalTime().isBefore(NIGHT_END);
    }
}
