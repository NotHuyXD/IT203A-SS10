interface RemoteControl {
    void powerOn();

    default void checkBattery() {
        System.out.println("Pin ổn định");
    }
}

public class Main {
    public static void main(String[] args) {
        RemoteControl smartLight = new RemoteControl() {
            @Override
            public void powerOn() {
                System.out.println("Đèn cảm ứng: Đèn đã bật.");
            }
        };

        System.out.println("--- KIỂM TRA THIẾT BỊ ---");
        smartLight.powerOn();
        smartLight.checkBattery();
    }
}