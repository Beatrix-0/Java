package bd.edu.seu.couriermanagmentsystem.Employee.Model;

public class Employe {
    private String empName;
    private String empBirth;
    private String empEmail;
    private String empPhone;
    private String empZone;
    private String empAddress;
    private String empPassword;
    private String empStatus;
    private int empcheck;

    public String getEmpPassword() {
        return empPassword;
    }

    public void setEmpPassword(String empPassword) {
        this.empPassword = empPassword;
    }

    public String getEmpName() {
        return empName;
    }

    public void setEmpName(String empName) {
        this.empName = empName;
    }

    public String getEmpBirth() {
        return empBirth;
    }

    public void setEmpBirth(String empBirth) {
        this.empBirth = empBirth;
    }

    public String getEmpEmail() {
        return empEmail;
    }

    public void setEmpEmail(String empEmail) {
        this.empEmail = empEmail;
    }

    public String getEmpPhone() {
        return empPhone;
    }

    public void setEmpPhone(String empPhone) {
        this.empPhone = empPhone;
    }

    public String getEmpZone() {
        return empZone;
    }

    public void setEmpZone(String empZone) {
        this.empZone = empZone;
    }

    public String getEmpAddress() {
        return empAddress;
    }

    public void setEmpAddress(String empAddress) {
        this.empAddress = empAddress;
    }

    public String getEmpStatus() {
        return empStatus;
    }

    public void setEmpStatus(String empStatus) {
        this.empStatus = empStatus;
    }

    public int getEmpcheck() {
        return empcheck;
    }

    public void setEmpcheck(int empcheck) {
        this.empcheck = empcheck;
    }
    public Employe() {};

    public Employe( String empName , String empBirth , String empEmail , String empPhone , String empZone , String empAddress , String empPassword , String empStatus , int empcheck) {
        this.empName = empName;
        this.empBirth = empBirth;
        this.empEmail = empEmail;
        this.empPhone = empPhone;
        this.empZone = empZone;
        this.empAddress = empAddress;
        this.empPassword = empPassword;
        this.empStatus = empStatus;
        this.empcheck = empcheck;
    }

}
