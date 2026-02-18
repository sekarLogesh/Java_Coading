package F52;

public class Inventory {
	private int Item_Id;
	private String Item_name;
	private String Course;
	private int Quantity_in_Stock;
	public Inventory(int item_Id, String item_name, String course, int quantity_in_Stock) {
		Item_Id = item_Id;
		Item_name = item_name;
		Course = course;
		Quantity_in_Stock = quantity_in_Stock;
	}
	public int getItem_Id() {
		return Item_Id;
	}
	public void setItem_Id(int item_Id) {
		Item_Id = item_Id;
	}
	public String getItem_name() {
		return Item_name;
	}
	public void setItem_name(String item_name) {
		Item_name = item_name;
	}
	public String getCourse() {
		return Course;
	}
	public void setCourse(String course) {
		Course = course;
	}
	public int getQuantity_in_Stock() {
		return Quantity_in_Stock;
	}
	public void setQuantity_in_Stock(int quantity_in_Stock) {
		Quantity_in_Stock = quantity_in_Stock;
	}
	@Override
	public String toString() {
		return "Inventory [Item_Id=" + Item_Id + ", Item_name=" + Item_name + ", Course=" + Course
				+ ", Quantity_in_Stock=" + Quantity_in_Stock + "]";
	}
	
	
	

}
