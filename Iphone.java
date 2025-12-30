package MobileSystem;

public class Iphone {
    private int phoneNum;
    private String callerName;
    private int phoneId;
    private int batteryLevel;
    private User user;

    Iphone(int phoneId, int batteryLevel){
        this.phoneId=phoneId;
        this.batteryLevel=batteryLevel;
    }
    Iphone(){

    }

    public int getPhoneNum() {
        return phoneNum;
    }

    public void setPhoneNum(int phoneNum) {
        this.phoneNum = phoneNum;
    }

    public String getCallerName() {
        return callerName;
    }

    public void setCallerName(String callerName) {
        this.callerName = callerName;
    }

    public int getPhoneId() {
        return phoneId;
    }

    public void setPhoneId(int phoneId) {
        this.phoneId = phoneId;
    }

    public int getBatteryLevel() {
        return batteryLevel;
    }

    public void setBatteryLevel(int batteryLevel) {
        this.batteryLevel = batteryLevel;
    }
    public void call(){
        System.out.print("Calling to ");
        System.out.print(user.getPhoneNum());
        System.out.println( );
        System.out.println(user.getCallerName());
    }
    public void heysiri(){
        System.out.println("Hey Siri");
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}

