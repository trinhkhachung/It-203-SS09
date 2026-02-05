package ss09;
import java.util.*;

public class EmployeeManagement {
    static List<Employee> employees = new ArrayList<>();
    static List<Manager> managers = new ArrayList<>();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n**********************MENU******************");
            System.out.println("1. Nhập thông tin nhân viên");
            System.out.println("2. Nhập thông tin quản lý");
            System.out.println("3. Tính lương nhân viên và quản lý");
            System.out.println("4. Hiển thị thông tin các nhân viên và quản lý");
            System.out.println("5. Sắp xếp các nhân sự theo lương giảm dần");
            System.out.println("6. Tính số lượng nhân viên và quản lý");
            System.out.println("7. Tìm kiếm nhân sự theo tên");
            System.out.println("8. Thoát");
            System.out.print("Chọn: ");
            choice = Integer.parseInt(scanner.nextLine());
        
        
            switch (choice) {
                case 1:
                    Employee emp = new Employee();
                    emp.inputData(scanner);
                    employees.add(emp);
                    break;

                case 2:
                    Manager mgr = new Manager();
                    mgr.inputManager(scanner);
                    managers.add(mgr);
                    break;

                case 3:
                    for (Employee e : employees)
                        e.calSalary();
                    for (Manager m : managers)
                        m.calSalary();
                    System.out.println("Đã tính lương xong!");
                    break;

                case 4:
                    System.out.println("=== DANH SÁCH NHÂN VIÊN ===");
                    for (Employee e : employees)
                        e.displayData();
                    System.out.println("=== DANH SÁCH QUẢN LÝ ===");
                    for (Manager m : managers)
                        m.displayData();
                    break;

                case 5:
                    List<Employee> all = new ArrayList<>();
                    all.addAll(employees);
                    all.addAll(managers);
                    all.sort((a, b) -> Double.compare(b.getSalary(), a.getSalary()));
                    for (Employee e : all)
                        e.displayData();
                    break; 
                case 6:
                    System.out.println("Số lượng nhân viên: " + employees.size());
                    System.out.println("Số lượng quản lý: " + managers.size());
                    break;  
                case 7:
                    System.out.print("Nhập tên cần tìm kiếm: ");
                    String nameToSearch = scanner.nextLine().toLowerCase();
                    System.out.println("Kết quả tìm kiếm:");
                    for (Employee e : employees) {
                        if (e.getName().toLowerCase().contains(nameToSearch)) {
                            e.displayData();
                        }
                    }
                    for (Manager m : managers) {
                        if (m.getName().toLowerCase().contains(nameToSearch)) {
                            m.displayData();
                        }
                    }
                    break;
                case 8:
                    System.out.println("Thoát chương trình!");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (choice != 8);
    }