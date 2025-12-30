package MobileSystem;
//3entities(iphone,android,user)
//variables--phone num;phon type;caller name
//user-- phone type;phone num;caller name unknown(imei) battery level
//android-- phone num;caller name;phoneId
//iphone-- phone num;caller name;phoneId
//method--call method(phone num)
// caller name g/s
//unique method(android-google assistent,iphone- hey siri)
//logic-call(phone num)
// print calling to phone num
//main  logic--user,android,iphone



public class Main {
    public static void main(String [] args) {
        User user = new User(1234, "Android", "rithik");
        System.out.println(user.getPhoneType());
        User user1 = new User();
        user1.setPhoneNum(1234);
        user1.setPhoneType("Iphone");
        user1.setCallerName("Raj");

        if(user.getPhoneType().equals("Android")){
            System.out.println("=====user:Android====");
            Android a = new Android(123, 90);
            a.setUser(user);
            user.setAndroid(a);
            a.call();
            a.googleassistant();
            System.out.println("Call");
        }
        System.out.println(user.getAndroid().getBatteryLevel());
        System.out.println(user.getAndroid().getPhoneId());
        System.out.println("======");

        if(user1.getPhoneType().equals("Iphone")){
            System.out.println("====user1:Iphone====");
            Iphone i=new Iphone();
            i.setPhoneId(345);
            i.setBatteryLevel(80);
            i.setUser(user1);
            user1.setIphone(i);
            i.call();
            i.heysiri();
            System.out.println("Call");
        }

        System.out.println(user1.getIphone().getBatteryLevel());
        System.out.println(user1.getIphone().getPhoneId());
        System.out.println("======");

    }



}

