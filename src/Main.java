import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double salary, lowestSalary, highestSalary, totalSalary, avgSalary = 0;
        lowestSalary = Integer.MAX_VALUE;
        highestSalary = Integer.MIN_VALUE;
        totalSalary = 0;
        double totalBonus = 0f;

        int totalEmployees = 0;
        do{
            System.out.println("======== MENU ========");
            System.out.println("1. Nhập lương nhân viên");
            System.out.println("2. Hiển thị thống kê");
            System.out.println("3. Tính tổng lương nhân viên");
            System.out.println("4. Thoát");
            System.out.print("Lựa chọn của bạn: ");
            int choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1:
                    salary = 0;
                    String salaryLevel = "";
                    System.out.println("----- Nhập lương nhan viên (nhập -1 để kết thúc) --------");
                    while(true){
                        System.out.print("Nhập lương: ");
                        salary = Double.parseDouble(sc.nextLine());
                        if(salary == -1 ) break;
                        if(salary < 0 || salary > 500000000){
                            System.out.println("Lương không hop lệ. Nhập lại.");
                            continue;
                        }
                        else if(salary < 5000000){
                            salaryLevel = "Thấp";
                            totalBonus += salary * 0.05f;
                        }
                        else if(salary < 15000000){
                            salaryLevel = "Trung Bình";
                            totalBonus += salary * 0.1f;
                        }
                        else if(salary < 50000000){
                            salaryLevel = "Khá";
                            totalBonus += salary * 0.15f;
                        }
                        else {
                            salaryLevel = "Cao";
                            if(salary < 100000000)
                                totalBonus += salary * 0.2f;
                            else
                                totalBonus += salary * 0.25f;
                        }
                        System.out.println("-> Phân loại: " + salaryLevel);
                        ++totalEmployees;
                        if(salary < lowestSalary){
                            lowestSalary = salary;
                        }
                        if(salary > highestSalary){
                            highestSalary = salary;
                        }
                        totalSalary += salary;
                        avgSalary = totalSalary / totalEmployees;
                    }
                    break;
                case 2:
                    System.out.println("--- Thống kê ---");
                    if(totalEmployees == 0){
                        System.out.println("Chưa có dữ liệu.");
                    }
                    else {
                        System.out.println("Số nhân viên: " + totalEmployees );
                        System.out.printf("Tổng lương: %.2f VND", totalSalary) ;
                        System.out.printf("\nLương Trung Bình: %.2f VND", avgSalary);
                        System.out.printf("\nLương cao nhất: %.2f VND", highestSalary);
                        System.out.printf("\nLương thấp nhất: %.2f VND\n", lowestSalary );

                    }
                    break;
                case 3:
                    System.out.println("--- Tính tổng số tiền thưởng nhân viên ---");
                    if(totalEmployees == 0){
                        System.out.println("Chưa có dữ liệu.");
                    }
                    else
                        System.out.printf("Tổng tiền thưởng nhân viên: %.2f VND\n", totalBonus);
                    break;
                case 4:
                    System.out.println("Kết thúc chương trình!");
                    System.exit(0);
                default:
                    System.out.println("Vui lòng nhập lựa chọn từ 1 - 4");
                    break;
            }
        }
        while(true);
    }
}
