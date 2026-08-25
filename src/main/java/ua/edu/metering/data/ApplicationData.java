package ua.edu.metering.data;

import ua.edu.metering.model.Bill;
import ua.edu.metering.model.Meter;
import ua.edu.metering.model.User;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ApplicationData implements Serializable {
    private final Map<String, User> users = new LinkedHashMap<>();
    private final Map<String, Meter> meters = new LinkedHashMap<>();
    private final List<Bill> bills = new ArrayList<>();

    public Map<String, User> getUsers() {
        return users;
    }

    public Map<String, Meter> getMeters() {
        return meters;
    }

    public List<Bill> getBills() {
        return bills;
    }
}
