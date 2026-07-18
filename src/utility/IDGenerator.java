package src.utility;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class IDGenerator {

    public static String generateUserId() {

        return "USR"
                +
                System.currentTimeMillis();

    }

    public static String generateComplaintId() {

        DateTimeFormatter formatter = DateTimeFormatter
                .ofPattern(
                        "yyyyMMddHHmmss");

        return "CMP"
                +
                LocalDateTime
                        .now()
                        .format(formatter);

    }

}