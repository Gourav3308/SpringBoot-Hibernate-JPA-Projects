package in.gm.main.beans;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Address {
	
	@Value("Forbesganj")
	private String city;
	
	@Value("05")
	private int wardno;
	
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public int getWardno() {
		return wardno;
	}
	public void setWardno(int wardno) {
		this.wardno = wardno;
	}
	@Override
	public String toString() {
		
		return "City :"+city+ ", Wardno :"+ wardno;
	}

}
