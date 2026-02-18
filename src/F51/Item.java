package F51;

public class Item {
	private int Item_Id;
	private String Item_name;
	private int unitcost;
	public Item(int item_Id, String item_name, int unitcost) {
		Item_Id = item_Id;
		Item_name = item_name;
		this.unitcost = unitcost;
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
	public int getUnitcost() {
		return unitcost;
	}
	public void setUnitcost(int unitcost) {
		this.unitcost = unitcost;
	}
	@Override
	public String toString() {
		return "Item [Item_Id=" + Item_Id + ", Item_name=" + Item_name + ", unitcost=" + unitcost + "]";
	}
	
	

}
