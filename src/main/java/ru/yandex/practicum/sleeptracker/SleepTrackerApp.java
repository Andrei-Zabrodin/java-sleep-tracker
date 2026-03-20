package ru.yandex.practicum.sleeptracker;

import ru.yandex.practicum.sleeptracker.functions.*;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;

public class SleepTrackerApp {

    //При создании класса для новой функции, необходимо добавить соответствующий экземпляр в список
    public static List<Function<List<SleepingSession>, SleepAnalysisResult>> functionList = Arrays.asList(
            new SessionCounter(),
            new ShortestSessionCalculator(),
            new LongestSessionCalculator(),
            new AverageSessionCalculator(),
            new BadSessionCounter(),
            new SleeplessNightCounter(),
            new UserCategorizer()
    );

    public static void main(String[] args) {
        try (BufferedReader br = new BufferedReader(new FileReader(args[0], StandardCharsets.UTF_8))) {
            List<SleepingSession> sessions = br.lines()
                    .map(SleepTrackerApp::createSession)
                    .filter(Optional::isPresent)
                    .map(Optional::get)
                    .toList();

            functionList.stream()
                    .map(function -> function.apply(sessions))
                    .forEach(System.out::println);

        } catch (IOException e) {
            System.out.println("Не удалось прочитать файл по указанному адресу!");
        }
    }

    public static Optional<SleepingSession> createSession(String line) {
        try {
            SleepingSession session = new SleepingSession(
                    line.split(";")[0].trim(),
                    line.split(";")[1].trim(),
                    line.split(";")[2].trim()
            );

            return Optional.of(session);
        } catch (RuntimeException e) {
            return Optional.empty();
        }
    }
}