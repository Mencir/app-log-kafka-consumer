package pe.edu.idat.app_log_kafka_consumer.model;

public class LogMessage {

    private String message;
    private String level;


    public LogMessage() {
    }


    public LogMessage(String message, String level) {
        this.message = message;
        this.level = level;
    }


    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    @Override
    public String toString() {
        return "LogMessage{" +
                "message='" + message + '\'' +
                ", level='" + level + '\'' +
                '}';
    }
}
