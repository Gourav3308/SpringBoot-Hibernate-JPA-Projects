package in.gm.main.service;

import java.util.List;

import in.gm.main.beans.Items;

public interface DbService {
	
	public boolean insert(int id2, String name2, int price2);
	public boolean update(int id2, int price2);
	public boolean delete(int id2);
	//public List<Items> select();
	public Items get1iteItems(int id2);

}
