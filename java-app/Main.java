import model.*;
import service.WorkflowService;

public class Main {
    public static void main(String[] args) {
        WorkflowService service = new WorkflowService();

        User employee = new User("EMP01", "EMPLOYEE");
        Request req = new Request("REQ1001", employee.getId(), "PENDING");

        service.create(req);
        service.approve("REQ1001");

        System.out.println("Workflow Executed");
    }
}
