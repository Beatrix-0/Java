package bd.edu.seu.couriermanagmentsystem.User.Model;

public class Courier {
    int tracking ;
    String receiverName;
    String receiverNumber;

    public String getReceiverEmail() {
        return receiverEmail;
    }

    public void setReceiverEmail(String receiverEmail) {
        this.receiverEmail = receiverEmail;
    }

    String pickupZone;
    String receiverAdsress;
    int weight;
    String status;
    String receiverEmail;

    public int getCheck() {
        return check;
    }

    public void setCheck(int check) {
        this.check = check;
    }

    int check ;

    public int getTracking() {
        return tracking;
    }

    public void setTracking(int tracking) {
        this.tracking = tracking;
    }

    public String getReceiverName() {
        return receiverName;
    }

    public void setReceiverName(String receiverName) {
        this.receiverName = receiverName;
    }

    public String getPickupZone() {
        return pickupZone;
    }

    public void setPickupZone(String pickupZone) {
        this.pickupZone = pickupZone;
    }

    public String getReceiverAdsress() {
        return receiverAdsress;
    }

    public String getReceiverNumber() {
        return receiverNumber;
    }

    public void setReceiverNumber(String receiverNumber) {
        this.receiverNumber = receiverNumber;
    }

    public void setReceiverAdsress(String receiverAdsress) {
        this.receiverAdsress = receiverAdsress;
    }

    public int getWeight() {
        return weight;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Courier() {};
    public Courier(int tracking, String receiverName, String receiverNumber, String pickupZone, String receiverAdsress, int weight, String status , int check , String receiverEmail) {
        this.tracking = tracking;
        this.receiverName = receiverName;
        this.receiverNumber = receiverNumber;
        this.pickupZone = pickupZone;
        this.receiverAdsress = receiverAdsress;
        this.weight = weight;
        this.status = status;
        this.check = check;
        this.receiverEmail = receiverEmail;
    }

    public Courier ( int tracking, String receiverName, String receiverNumber, String pickupZone, String receiverAdsress, int weight, String status){
        this.tracking = tracking;
        this.receiverName = receiverName;
        this.receiverNumber = receiverNumber;
        this.pickupZone = pickupZone;
        this.receiverAdsress = receiverAdsress;
        this.weight = weight;
        this.status = status;
    }
}
