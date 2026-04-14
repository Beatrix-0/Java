package bd.edu.seu.couriermanagmentsystem.User.Model;

public class Transaction {
    private String userDate ;
    private String userAmount ;
    private String userType ;
    private String userEmail ;
    private String userCheck ;

    public String getUserCheck() {
        return userCheck;
    }

    public void setUserCheck(String userCheck) {
        this.userCheck = userCheck;
    }

    public String getUserDate() {
        return userDate;
    }

    public void setUserDate(String userDate) {
        this.userDate = userDate;
    }

    public String getUserAmount() {
        return userAmount;
    }

    public void setUserAmount(String userAmount) {
        this.userAmount = userAmount;
    }

    public String getUserType() {
        return userType;
    }

    public void setUserType(String userType) {
        this.userType = userType;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    public Transaction(String userDate, String userAmount, String userType, String userEmail , String userCheck) {
        this.userDate = userDate;
        this.userAmount = userAmount;
        this.userType = userType;
        this.userEmail = userEmail;
        this.userCheck = userCheck;
    }

    public Transaction() {};
}
