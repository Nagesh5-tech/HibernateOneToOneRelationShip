package OneToOneHiberanateProject.One;

import java.util.Objects;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table
public class Book {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	int id;
	
	@Column
	String name;
	@Column
	int price;
	@Column
	int noofpages;
	
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name="id",referencedColumnName="id")
	Author author;
	
	
	
	public Book() {
		super();
	}



	public int getId() {
		return id;
	}



	public void setId(int id) {
		this.id = id;
	}



	public String getName() {
		return name;
	}



	public void setName(String name) {
		this.name = name;
	}



	public int getPrice() {
		return price;
	}



	public void setPrice(int price) {
		this.price = price;
	}



	public int getNoofpages() {
		return noofpages;
	}



	public void setNoofpages(int noofpages) {
		this.noofpages = noofpages;
	}



	public Author getAuthor() {
		return author;
	}



	public void setAuthor(Author author) {
		this.author = author;
	}



	public Book(int id, String name, int price, int noofpages, Author author) {
		super();
		this.id = id;
		this.name = name;
		this.price = price;
		this.noofpages = noofpages;
		this.author = author;
	}



	public Book(String name, int price, int noofpages) {
		super();
		this.name = name;
		this.price = price;
		this.noofpages = noofpages;
		
	}



	@Override
	public int hashCode() {
		return Objects.hash(author, id, name, noofpages, price);
	}



	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Book other = (Book) obj;
		return Objects.equals(author, other.author) && id == other.id && Objects.equals(name, other.name)
				&& noofpages == other.noofpages && price == other.price;
	}



	@Override
	public String toString() {
		return "Book [id=" + id + ", name=" + name + ", price=" + price + ", noofpages=" + noofpages + ", author="
				+ author + "]";
	}
	

	
	
	
}
