package labjavaoop;
/*
Khá · Tổng hợp bốn tính chất
Tạo abstract class Vehicle có mã xe và số kiện đang chở ở private. Viết boolean load(int parcels), chỉ nhận số kiện dương và trong sức chứa còn lại. Thêm getLoaded(), abstract int capacity() và abstract int feePerParcel(). Bike chở tối đa 5 kiện, giá 10.000 đồng/kiện. Van chở tối đa 20 kiện, giá 7.000 đồng/kiện. Viết totalFee() nhân số kiện đã nhận với đơn giá. Duyệt Vehicle[] để tính tổng phí.
Ca kiểm thử  Bike nhận 4 kiện → true, nhận thêm 2 → false, phí 40000. Van nhận 10 → true, nhận 0 → false, phí 70000. Tổng đội xe → 110000.
Gợi ý  Kiểm tra parcels > capacity() - loaded trước khi cộng. Khi duyệt mảng, tính phí qua Vehicle và giải thích vị trí thể hiện từng tính chất.

*/

//
abstract class Vehicle {
    private String code;
    private int loaded;

    public Vehicle(String code) {
        this.code = code;
        this.loaded = 0;
    }

    public String getCode() {
        return code;
    }

    public int getLoaded() {
        return loaded;
    }

    public abstract int capacity();

    public abstract int feePerParcel();

    public boolean load(int parcels) {
        if (parcels <= 0 || parcels > capacity() - loaded) {
            return false;
        }
        loaded += parcels;
        return true;
    }

    public int totalFee() {
        return loaded * feePerParcel();
    }
}

class Bike extends Vehicle {
    public Bike(String code) {
        super(code);
    }

    @Override
    public int capacity() {
        return 5;
    }

    @Override
    public int feePerParcel() {
        return 10_000;
    }
}

class Van extends Vehicle {
    public Van(String code) {
        super(code);
    }

    @Override
    public int capacity() {
        return 20;
    }

    @Override
    public int feePerParcel() {
        return 7_000;
    }
}
//

//
public class Bai10 {
    public static void main(String[] args) {
        Vehicle bike = new Bike("BIKE-01");
        Vehicle van = new Van("VAN-01");

        System.out.println("Bike nhan 4 kien : " + bike.load(4));
        System.out.println("Bike nhan them 2 kien : " + bike.load(2));
        System.out.println("Phi Bike : " + bike.totalFee());

        System.out.println("Van nhan 10 kien : " + van.load(10));
        System.out.println("Van nhan 0 kien : " + van.load(0));
        System.out.println("Phi Van : " + van.totalFee());

        Vehicle[] fleet = { bike, van };
        int totalFleetFee = 0;
        for (Vehicle v : fleet) {
            totalFleetFee += v.totalFee();
        }
        System.out.println("Tong doi xe : " + totalFleetFee);
    }
}
