package ru.yandex.practicum.sleeptracker;

public enum UserCategory {
    LARK("Жаворонок"),
    OWL("Сова"),
    PIDGEON("Голубь");

    private String name;

    UserCategory(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return name;
    }

}
