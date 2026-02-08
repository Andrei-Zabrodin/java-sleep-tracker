package ru.yandex.practicum.sleeptracker.functions;

import ru.yandex.practicum.sleeptracker.SleepAnalysisResult;
import ru.yandex.practicum.sleeptracker.SleepingSession;

import java.time.*;
import java.util.List;
import java.util.function.Function;

public class SleeplessNightCounter implements Function<List<SleepingSession>, SleepAnalysisResult> {

    private static final String DESCRIPTION = "Количество бессонных ночей: ";
    private static final LocalTime NIGHT_END = LocalTime.of(6, 0);
    private static final LocalTime NOON = LocalTime.of(12, 0);

    @Override
    public SleepAnalysisResult apply(List<SleepingSession> list) {
        if (list.isEmpty()) {
            return new SleepAnalysisResult(DESCRIPTION, 0);
        }

        LocalDate startDate = list.getFirst().getStart().toLocalDate();
        LocalDate endDate = list.getLast().getEnd().toLocalDate();
        int loggingPeriodInDays = Period.between(startDate, endDate).getDays();

        LocalTime startTime = list.getFirst().getStart().toLocalTime();
        if (startTime.isBefore(NOON)) { //если логирование началось до полудня, то учитываем ещё и предыдущую ночь
            loggingPeriodInDays++;
        }

        int sleepfulNightCount = list.stream()
                //отсеиваем сон, который начался и закончился в один и тот же день, и при этом начался не в ночное время
                //таким образом, отфильтровываем бессонные ночи дневной сон
                .filter(session ->
                        session.getStart().toLocalDate().isBefore(session.getEnd().toLocalDate()) ||
                                session.getStart().toLocalTime().isBefore(NIGHT_END)
                )
                .map(session -> session.getEnd().toLocalDate())
                .distinct() //убираем сессии-повторы, если было две и более сессии в одну небессонную ночь
                .toList()
                .size();

        int result = loggingPeriodInDays - sleepfulNightCount;

        return new SleepAnalysisResult(DESCRIPTION, result);
    }
}
