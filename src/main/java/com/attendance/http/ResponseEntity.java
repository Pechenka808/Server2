package com.attendance.http;

import java.util.Objects;

public class ResponseEntity<T> {
    private final T data;
    private final int status;

    public ResponseEntity(T data, int status) {
        this.data = data;
        this.status = status;
    }

    public T getData() {
        return data;
    }

    public int getStatus() {
        return status;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        ResponseEntity<?> that = (ResponseEntity<?>) o;
        return status == that.status && Objects.equals(data, that.data);
    }

    @Override
    public int hashCode() {
        return Objects.hash(data, status);
    }
}