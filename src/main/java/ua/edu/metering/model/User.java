package ua.edu.metering.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class User implements Serializable {
    private final String id;
    private String fullName;
    private String email;
    private final List<String> meterIds = new ArrayList<>();

    public User(String id, String fullName, String email) {
        this.id = requireText(id, "Ідентифікатор");
        this.fullName = requireText(fullName, "Ім'я");
        this.email = requireText(email, "Електронна пошта");
    }

    public void addMeter(String meterId) {
        if (!meterIds.contains(meterId)) {
            meterIds.add(meterId);
        }
    }

    public String getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public String getEmail() {
        return email;
    }

    public List<String> getMeterIds() {
        return Collections.unmodifiableList(meterIds);
    }

    private static String requireText(String value, String field) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(field + " не може бути порожнім");
        }
        return value.trim();
    }
}
