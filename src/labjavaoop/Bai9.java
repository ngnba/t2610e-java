package labjavaoop;
/*
Khá · Trừu tượng và đa hình
Tạo abstract class Course có tên, số buổi private và constructor chỉ chấp nhận 1–30 buổi. Nếu số buổi sai, ném IllegalArgumentException. Khai báo abstract int feePerSession(). Viết final int totalFee() dùng công thức số buổi nhân đơn giá. Hai lớp OnlineCourse và LabCourse có đơn giá tương ứng 100.000 và 180.000 đồng. Duyệt Course[] để tính tổng.
Ca kiểm thử  OnlineCourse 3 buổi → 300000. LabCourse 2 buổi → 360000. Tổng → 660000. Tạo khóa 0 buổi hoặc 31 buổi phải báo IllegalArgumentException.
Gợi ý  Kiểm tra số buổi trong constructor Course. Cho hai lớp con ghi đè feePerSession() và dùng chung totalFee().
*/

//abstract class, class
abstract class Course {
    private String name;
    private int sessions;

    public Course(String name, int sessions) {
        if (sessions < 1 || sessions > 30) {
            throw new IllegalArgumentException("So buoi phai nam trong khoang 1-30");
        }
        this.name = name;
        this.sessions = sessions;
    }

    public String getName() {
        return name;
    }

    public int getSessions() {
        return sessions;
    }

    public abstract int feePerSession();

    public final int totalFee() {
        return sessions * feePerSession();
    }
}

class OnlineCourse extends Course {
    public OnlineCourse(String name, int sessions) {
        super(name, sessions);
    }

    @Override
    public int feePerSession() {
        return 100_000;
    }
}

class LabCourse extends Course {
    public LabCourse(String name, int sessions) {
        super(name, sessions);
    }

    @Override
    public int feePerSession() {
        return 180_000;
    }
}
//

//Main
public class Bai9 {
    public static void main(String[] args) {
        Course[] courses = {
            new OnlineCourse("Lop hoc Online", 3), //ten lop hoc, so buoi
            new LabCourse("Lop hoc Lab", 2), //ten lop hoc, so buoi
            
        };

        int grandTotal = 0;
        for (Course course : courses) {
            int fee = course.totalFee();
            System.out.println(course.getName() + " -> " + fee);
            grandTotal += fee;
        }
        System.out.println("Tong -> " + grandTotal);

        // Kiem tra ngoai le voi so buoi ngoai khoang 1-30 
        /*
        int[] invalidSessions = {0, 31};
        for (int s : invalidSessions) {
            try {
                new OnlineCourse("Khoa loi", s);
            } catch (IllegalArgumentException e) {
                System.out.println("Bat duoc loi voi " + s + " buoi: " + e.getMessage());
            }
        }
        */

        /*
            try {
                new OnlineCourse("Khoa loi", 0);
            } catch (IllegalArgumentException e) {
                System.out.println("Loi: " + e.getMessage());
            }
        */
        
        //

    }
}
