package hiber.OneToMany.entity;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="PassengerList")
public class passengers 
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	int id;
	
	@ManyToOne
	airport air;
	
	
	public airport getAir() {
		return air;
	}
	public void setAir(airport air) {
		this.air = air;
	}
	String Name;

	int Age;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return Name;
	}
	public void setName(String name) {
		this.Name = name;
	}
	public int getAge() {
		return Age;
	}
	public void setAge(int age) {
		Age = age;
	}
	@Override
	public String toString() {
		return "passengers [id=" + id + ", Name=" + Name + ", Age=" + Age + "]";
	}
	public passengers(String name, int age) {
		super();
		
		this.Name = name;
		this.Age = age;
	}
	public passengers() {
		super();
	}
	
	
	

}
