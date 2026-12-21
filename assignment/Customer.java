import java.lang.*;
import java.io.*;

public class Customer
{
	private String customerName;
	private String staffPin;
	private String orderType;
	private String foodItems;
	private String tableNo;
	private String specialNote;
	private File file;
	private FileWriter fwriter;
	
	public Customer()
	{
	}
	
	public Customer(String customerName, String staffPin, String orderType, String foodItems, String tableNo, String specialNote)
	{
		this.customerName = customerName;
		this.staffPin = staffPin;
		this.orderType = orderType;
		this.foodItems = foodItems;
		this.tableNo = tableNo;
		this.specialNote = specialNote;
	}
	
	public void setCustomerName(String customerName) { this.customerName = customerName; }
	public void setStaffPin(String staffPin) { this.staffPin = staffPin; }
	public void setOrderType(String orderType) { this.orderType = orderType; }
	public void setFoodItems(String foodItems) { this.foodItems = foodItems; }
	public void setTableNo(String tableNo) { this.tableNo = tableNo; }
	public void setSpecialNote(String specialNote) { this.specialNote = specialNote; }
	
	public String getCustomerName() { return customerName; }
	public String getStaffPin() { return staffPin; }
	public String getOrderType() { return orderType; }
	public String getFoodItems() { return foodItems; }
	public String getTableNo() { return tableNo; }
	public String getSpecialNote() { return specialNote; }
	
	public void insertInfo()
	{
		try
		{
			file = new File("userdata.txt");
			file.createNewFile();
			fwriter = new FileWriter(file, true);
			fwriter.write("========================================\r\n");
			fwriter.write("Customer Name : " + customerName + "\r\n");
			fwriter.write("Staff PIN     : " + staffPin + "\r\n");
			fwriter.write("Order Type    : " + orderType + "\r\n");
			fwriter.write("Food Items    : " + foodItems + "\r\n");
			fwriter.write("Table No      : " + tableNo + "\r\n");
			fwriter.write("Special Note  : " + specialNote + "\r\n");
			fwriter.write("========================================\r\n");
			fwriter.flush();
			fwriter.close();
		}
		catch(IOException ioe)
		{
			ioe.printStackTrace();
		}
	}
}