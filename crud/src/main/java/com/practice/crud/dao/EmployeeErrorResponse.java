package com.practice.crud.dao;

public class EmployeeErrorResponse {
        private int status;
        private String message;
        private long timeStampMillis;

        public EmployeeErrorResponse (){}

        public EmployeeErrorResponse (int status,String message, long timeStampMillis){
            this.message = message;
            this.status = status;
            this.timeStampMillis = timeStampMillis;
        }

        public int getStatus() {
            return status;
        }

        public void setStatus(int status) {
            this.status = status;
        }

        public String getMessage() {
            return message;
        }

        public void setMessage(String message) {
            this.message = message;
        }

        public long getTimeStampMillis() {
            return timeStampMillis;
        }

        public void setTimeStampMillis(long timeStampMillis) {
            this.timeStampMillis = timeStampMillis;
        }
    }
