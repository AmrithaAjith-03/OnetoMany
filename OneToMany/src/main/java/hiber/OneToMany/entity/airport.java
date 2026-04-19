package hiber.OneToMany.entity;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="Airport")
public class airport 
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	int id;
	String AirportName;
	
	@OneToMany
	
  List<passengers>ps;
  
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getAirportName() {
		return AirportName;
	}
	public void setAirportName(String airportName) {
		this.AirportName = airportName;
	}
	@Override
	public String toString() {
		return "airport [id=" + id + ", AirportName=" + AirportName + "]";
	}
	public airport( String airportName) {
		super();
	
		AirportName = airportName;
	}
	public airport() {
		super();
	}
	public List<passengers> getPs() {
		return ps;
	}
	public void setPs(List<passengers> ps) {
		this.ps = ps;
	}
	

}
