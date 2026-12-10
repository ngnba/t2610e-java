package labjavaoop;
/*
Vừa · Interface và đa hình
Khai báo Notifier với void send(String message). Viết EmailNotifier và SmsNotifier triển khai interface. Hai lớp mô phỏng gửi bằng cách in tiền tố EMAIL hoặc SMS trước nội dung. Viết broadcast(Notifier[] channels, String message) để dùng mọi kênh theo thứ tự trong mảng.
Ca kiểm thử  Với EmailNotifier rồi SmsNotifier và nội dung Lich hoc moi, in hai dòng EMAIL Lich hoc moi và SMS Lich hoc moi.
Gợi ý  Trong mỗi lớp, khai báo public void send(String message). Trong broadcast(), gọi send() qua biến kiểu Notifier.

*/

//interface
interface Notifier {
    void send(String message);
}
//

//class
class EmailNotifier implements Notifier {
    @Override
    public void send(String message) {
        System.out.println("EMAIL " + message);
    }
}

class SmsNotifier implements Notifier {
    @Override
    public void send(String message) {
        System.out.println("SMS " + message);
    }
}

class NotificationService {
    public static void broadcast(Notifier[] channels, String message) {
        for (Notifier channel : channels) {
            channel.send(message);
        }
    }
}
//

//class chinh
public class Bai7 {
    //da chuyen sang class rieng - code cu
    /*
        public static void broadcast(Notifier[] channels, String message) {
        for (Notifier channel : channels) {
            channel.send(message);
        }
    }
    */
    //


    public static void main(String[] args) {
        Notifier[] channels = {
            new EmailNotifier(),
            new SmsNotifier()
        };

        //code cu
        //broadcast(channels, "Lich hoc moi");
        NotificationService.broadcast(channels, "Lich hoc moi");
    }
}
