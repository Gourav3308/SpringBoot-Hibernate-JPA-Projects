package in.gm.main.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.gm.main.beans.Items;
import in.gm.main.dao.DbConn;


@Service
public class DbServiceImp implements DbService{

	@Autowired
	private DbConn db;
	
	@Override
	public boolean insert(int id2, String name2, int price2) {
		
		boolean status=db.insertion(id2, name2, price2);
		return status;
	}

	@Override
	public boolean update(int id2, int price2) {
		boolean status=db.updation(id2, price2);
		return status;
	}

	@Override
	public boolean delete(int id2) {
		boolean status=db.deletion(id2);
		return status;
	}

	@Override
	public Items get1iteItems(int id2) {
		Items it=db.getOneItems(id2);
		return it;
	}

//	@Override
//	public List<Items> select() {
//		List<Items> i=db.seletion();
//		return i;
//	}

}
