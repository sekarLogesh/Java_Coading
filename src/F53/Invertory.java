package F53;

public class Invertory {
	private int item_number;
	private String item_name;
	
	private int item_cost;
	private String item_category;
	public Invertory(int item_number, String item_name, int item_cost, String item_category) {
		this.item_number = item_number;
		this.item_name = item_name;
		this.item_cost = item_cost;
		this.item_category = item_category;
	}
	public int getItem_number() {
		return item_number;
	}
	public void setItem_number(int item_number) {
		this.item_number = item_number;
	}
	public String getItem_name() {
		return item_name;
	}
	public void setItem_name(String item_name) {
		this.item_name = item_name;
	}
	public int getItem_cost() {
		return item_cost;
	}
	public void setItem_cost(int item_cost) {
		this.item_cost = item_cost;
	}
	public String getItem_category() {
		return item_category;
	}
	public void setItem_category(String item_category) {
		this.item_category = item_category;
	}
	@Override
	public String toString() {
		return "Invertory [item_number=" + item_number + ", item_name=" + item_name + ", item_cost=" + item_cost
				+ ", item_category=" + item_category + "]";
	}
	
	
	


}
