package task3;

import task2.Order;

import java.util.ArrayList;

public class Lesson {
    private String lessonTitle;
    private String courseName;
    private int durationMinutes;

    public Lesson(String lessonTitle, String courseName, int durationMinutes) {
        this.lessonTitle = lessonTitle;
        this.courseName = courseName;
        this.durationMinutes = durationMinutes;
    }

    public String getLessonTitle() {
        return lessonTitle;
    }

    public void setLessonTitle(String lessonTitle) {
        this.lessonTitle = lessonTitle;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    @Override
    public String toString() {
        return "Lesson{" +
                "lessonTitle='" + lessonTitle + '\'' +
                ", courseName='" + courseName + '\'' +
                ", durationMinutes=" + durationMinutes +
                '}';
    }




    }

