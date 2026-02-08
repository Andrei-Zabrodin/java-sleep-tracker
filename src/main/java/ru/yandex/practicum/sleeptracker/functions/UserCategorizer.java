package ru.yandex.practicum.sleeptracker.functions;

import ru.yandex.practicum.sleeptracker.SleepAnalysisResult;
import ru.yandex.practicum.sleeptracker.SleepingSession;
import ru.yandex.practicum.sleeptracker.UserCategory;

import java.time.LocalTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

public class UserCategorizer implements Function<List<SleepingSession>, SleepAnalysisResult> {

    private static final String DESCRIPTION = "Ваш хронотип: ";
    private static final LocalTime NIGHT_END = LocalTime.of(6, 0);
    private static final LocalTime OWL_EARLIEST_FALLING_ASLEEP = LocalTime.of(23, 0);
    private static final LocalTime OWL_EARLIEST_WAKING = LocalTime.of(9, 0);
    private static final LocalTime LARK_LATEST_FALLING_ASLEEP = LocalTime.of(22, 0);
    private static final LocalTime LARK_LATEST_WAKING = LocalTime.of(7, 0);


    @Override
    public SleepAnalysisResult apply(List<SleepingSession> list) {
        Map<UserCategory, Long> categoryMap = list.stream()
                //отсеиваем сон, который начался и закончился в один и тот же день, и при этом начался не в ночное время
                //таким образом, отфильтровываем бессонные ночи дневной сон
                .filter(session ->
                session.getStart().toLocalDate().isBefore(session.getEnd().toLocalDate()) ||
                        session.getStart().toLocalTime().isBefore(NIGHT_END)
                )
                .map(session -> {
                    if ((session.getStart().toLocalTime().isAfter(OWL_EARLIEST_FALLING_ASLEEP)  ||
                            session.getStart().toLocalTime().isBefore(OWL_EARLIEST_WAKING)) &&
                            session.getEnd().toLocalTime().isAfter(OWL_EARLIEST_WAKING)) {

                        return UserCategory.OWL;
                    } else if (session.getStart().toLocalTime().isBefore(LARK_LATEST_FALLING_ASLEEP) &&
                            session.getEnd().toLocalTime().isBefore(LARK_LATEST_WAKING)) {

                        return UserCategory.LARK;
                    } else {
                        return UserCategory.PIDGEON;
                    }
                })
                .collect(Collectors.groupingBy(category -> category, Collectors.counting()));

        Optional<Map.Entry<UserCategory, Long>> maxEntry = categoryMap.entrySet().stream()
                .max(Map.Entry.comparingByValue());

        Optional<Map.Entry<UserCategory, Long>> secondToMaxEntry = categoryMap.entrySet().stream()
                .sorted(Map.Entry.<UserCategory, Long>comparingByValue().reversed())
                .skip(1)
                .findFirst();

        UserCategory result;
        if (maxEntry.isPresent() &&
                (secondToMaxEntry.isEmpty() || secondToMaxEntry.get().getValue() != maxEntry.get().getValue())) {
            result = maxEntry.get().getKey();
        } else {
            result = UserCategory.PIDGEON;
        }

        return new SleepAnalysisResult(DESCRIPTION, result);
    }
}
