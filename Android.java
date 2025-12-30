package MobileSystem;

public class Android {
        private int phoneNum;
        private int phoneId;
        private int batteryLevel;
        private User user;

        Android(int phoneId, int batteryLevel){
            this.phoneId=phoneId;
            this.batteryLevel=batteryLevel;
        }
        Android(){

        }

        public int getPhoneNum() {
            return phoneNum;
        }

        public void setPhoneNum(int phoneNum) {
            this.phoneNum = phoneNum;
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
            System.out.print(this.user.getPhoneNum());
            System.out.println(  );
            System.out.println(this.user.getCallerName());
        }
        public void googleassistant(){
            System.out.println("Google Assistant is ready to access");
        }

        public User getUser() {
            return user;
        }

        public void setUser(User user) {
            this.user = user;
        }
    }

