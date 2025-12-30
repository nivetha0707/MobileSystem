package MobileSystem;

public class User {
    private int phoneNum;
    private String phoneType;
    private String callerName;
    private int phoneId;
    private int batteryLevel;
    private Android android;
    private Iphone iphone;

    User(int phoneNum,String phoneType,String callerName){
        this.phoneNum=phoneNum;
        this.phoneType=phoneType;
        this.callerName=callerName;

    }
    User(){

    }
    public int getPhoneNum() {
        return phoneNum;
    }

    public void setPhoneNum(int phoneNum) {
        this.phoneNum = phoneNum;
    }

    public String getPhoneType() {
        return phoneType;
    }

    public void setPhoneType(String phoneType) {
        this.phoneType = phoneType;
    }

    public String getCallerName() {
        return callerName;
    }

    public void setCallerName(String callerName) {
        this.callerName = callerName;
    }

    public Android getAndroid() {
        return android;
    }

    public void setAndroid(Android android) {
        this.android = android;
    }

    public Iphone getIphone() {
        return iphone;
    }

    public void setIphone(Iphone iphone) {
        this.iphone = iphone;
    }
}

