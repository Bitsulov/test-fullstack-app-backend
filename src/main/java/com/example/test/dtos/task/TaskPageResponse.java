package com.example.test.dtos.task;

import java.util.List;

public class TaskPageResponse {
    List<TaskResponse> tasksList;
    boolean hasNext;
    Long cursor;

    public TaskPageResponse() {}

    public TaskPageResponse(List<TaskResponse> tasksList, boolean hasNext, Long cursor) {
        this.tasksList = tasksList;
        this.hasNext = hasNext;
        this.cursor = cursor;
    }

    public List<TaskResponse> getTaskList() {
        return tasksList;
    }

    public void setTaskList(List<TaskResponse> taskList) {
        tasksList = taskList;
    }

    public Long getCursor() {
        return cursor;
    }

    public void setCursor(Long cursor) {
        this.cursor = cursor;
    }

    public boolean isHasNext() {
        return hasNext;
    }

    public void setHasNext(boolean hasNext) {
        this.hasNext = hasNext;
    }
}
