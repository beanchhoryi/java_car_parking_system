/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ParkingManagement;

public class CustomerData {
    String plate;
    String phone;
    String timeIn;
    String parkId;
    String status;
    long payment;
    String timeOut;

    public CustomerData(String plate, String phone, String timeIn, String parkId, String status, long payment, String timeOut) {
        this.plate = plate;
        this.phone = phone;
        this.timeIn = timeIn;
        this.parkId = parkId;
        this.status = status;
        this.payment = payment;
        this.timeOut = timeOut;
    }

    public String getParkId() {
        return parkId;
    }
    
    public String getPlateNumber() {
        return plate;
    }
    
    public String getPhoneNumber() {
        return phone;
    }

    public String getTimeIn() {
        return timeIn;
    }
    
    public String getStatus(){
        return status;
    }
    
    public long getPayment(){
        return payment;
    }
    
    public String getTimeOut(){
        return timeOut;
    }
    
    public void setPlateNumber(String plate) {
        this.plate = plate;
    }

    public void setPhoneNumber(String phone) {
        this.phone = phone;
    }

    public void setParkId(String parkId) {
        this.parkId = parkId;
    }

    public void setTimeIn(String timeIn) {
        this.timeIn = timeIn;
    }
    
    public void setStatus(String status){
        this.status = status;
    }

    public void setPayment(long payment){
        this.payment = payment;
    }
    
    public void setTimeOut(String timeOut){
        this.timeOut = timeOut;
    }

    public String toString() {
        return "Plate: " + plate + "\nPhone: " + "\nTime In: " + timeIn;
    }
      
}


