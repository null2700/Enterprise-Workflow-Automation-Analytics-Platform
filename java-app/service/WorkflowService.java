package service;

import model.Request;
import util.FileUtil;
import java.util.*;

public class WorkflowService {
    private static final String FILE = "data/requests.csv";

    public void create(Request r) {
        FileUtil.append(FILE, r.toCSV());
    }

    public void approve(String requestId) {
        List<String> rows = FileUtil.read(FILE);
        List<String> updated = new ArrayList<>();

        for (String r : rows) {
            String[] parts = r.split(",");
            if (parts[0].equals(requestId)) {
                updated.add(parts[0] + "," + parts[1] + ",APPROVED");
            } else {
                updated.add(r);
            }
        }
        FileUtil.overwrite(FILE, updated);
    }
}
