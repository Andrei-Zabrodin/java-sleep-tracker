package ru.yandex.practicum.sleeptracker;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

public class SleepingSession {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd.MM.yy HH:mm");

    private LocalDateTime sessionStart;
    private LocalDateTime sessionEnd;
    private SleepQuality sleepQuality;
    private Duration sessionDuration;

    public SleepingSession(String sessionStartString, String sessionEndString, String sleepQualityString) {
        sessionStart = LocalDateTime.parse(sessionStartString, FORMATTER);
        sessionEnd = LocalDateTime.parse(sessionEndString, FORMATTER);
        sessionDuration = Duration.between(sessionStart, sessionEnd);
        sleepQuality = SleepQuality.valueOf(sleepQualityString);
    }

    public Duration getDuration() {
        return sessionDuration;
    }

    public SleepQuality getQuality() {
        return sleepQuality;
    }

    public LocalDateTime getStart() {
        return sessionStart;
    }

    public LocalDateTime getEnd() {
        return sessionEnd;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;

        SleepingSession that = (SleepingSession) o;
        return Objects.equals(sessionStart, that.sessionStart) && Objects.equals(sessionEnd, that.sessionEnd) && sleepQuality == that.sleepQuality;
    }
}
