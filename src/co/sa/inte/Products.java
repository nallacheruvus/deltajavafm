package co.sa.inte;

public record Products(int id,String name,float price) {
	@Override
	public final String toString() {
			return id+" "+name+" "+price+" ₹";
	}
}
