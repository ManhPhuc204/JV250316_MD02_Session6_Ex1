package Ex1;

import java.util.Arrays;
import java.util.Scanner;

public class StudentManagement {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] scores = null ;
        int choice;
        do {
            System.out.println("************** QUẢN LÝ SINH VIÊN ****************");
            System.out.println("1. Nhập danh sách các sinh viên");
            System.out.println("2. In danh sách các sinh viên");
            System.out.println("3. Tính điểm trung bình của các sinh viên");
            System.out.println("4. Tìm điểm cao nhất và thấp nhất");
            System.out.println("5. Đếm số lượng sinh viên đạt và trượt");
            System.out.println("6. Sắp xếp điểm tăng dần");
            System.out.println("7. Thống kê số lượng sinh viên giỏi và suất sắc");
            System.out.println("8. Thoát");
            System.out.print("Nhập lựa chọn của bạn: ");
            choice = Integer.parseInt(sc.nextLine());
            switch (choice){
                case 1:
                    System.out.print("Nhập số lượng sinh viên: ");
                    int n = Integer.parseInt(sc.nextLine());

                    scores = new double[n];
                    for (int i = 0; i < n; i++) {
                        do {
                            System.out.print("Nhập điểm sinh viên thứ "+(i+1)+" : ");
                            scores[i] = Double.parseDouble(sc.nextLine());
                        } while (scores[i]< 0 || scores[i] > 10);
                    }
                    break;
                case 2:
                    System.out.println("Danh sách điểm: ");
                    for (int i = 0; i < scores.length; i++) {
                        System.out.println("Sinh viên "+(i+1)+" : " +scores[i]);
                    }
                    break;
                case 3:
                    double sum = 0;
                    for (double score : scores) {
                        sum += score;
                    }
                    double avg = sum / scores.length;
                    System.out.println("Điểm trung bình: " + avg);
                    break;
                case 4:
                    double max = scores[0];
                    double min = scores[0];
                    for (double score : scores) {
                        if (score > max) {
                            max = score;
                        }
                        if (score < min) {
                            min = score;
                        }
                    }
                    System.out.println("Điểm cao nhất: " + max);
                    System.out.println("Điểm thấp nhất: " + min);
                    break;
                case 5:
                    int pass = 0;
                    int fail = 0;
                    for (double score : scores) {
                        if (score >= 5) {
                            pass++;
                        } else {
                            fail++;
                        }
                    }
                    System.out.println("Số sinh viên đạt: " + pass);
                    System.out.println("Số sinh viên trượt: " + fail);
                    break;
                case 6:
                    for (int i = 0; i < scores.length-1; i++) {
                        for (int j = 0; j < scores.length-i-1; j++) {
                            if (scores[j] > scores[j+1]){
                                double temp = scores[j];
                                scores[j] = scores[j+1];
                                scores[j+1] = temp;
                            }
                        }
                    }
                    System.out.println("Danh sách sau khi sắp xếp: ");
                    System.out.println(Arrays.toString(scores));
                    break;
                case 7:
                    int excellent = 0;
                    for (double score : scores){
                        if (score >= 8){
                            excellent++;
                        }
                    }
                    System.out.println("Số lượng sinh viên giỏi/xuất sắc: "+excellent);
                    break;
                case 8:
                    System.out.println("Thoát chương trình !");
                    break;
                default:
                    System.out.println("Vui lòng chọn lại yêu cầu (từ 1 - 8)");
            }
        } while (choice != 8);
    }
}
