package in.gm.main.dao;

import java.util.List;

import in.gm.main.beans.Items;

public interface DbConn {

	public boolean insertion(int id, String name, int price);
	public boolean updation(int id, int price);
	public boolean deletion(int id);
	//public List<Items>seletion();
	public Items getOneItems(int id);
}
