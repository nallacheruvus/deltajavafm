package co.sa.inte;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DbUtilCls implements DbInte {
	private int counter;
	static Connection conn=null;	
	
	static {
			try {
				conn=DriverManager.getConnection(DB_URL, uname, pass);
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	
	public List<Products> retProds(){
		List<Products> lsp=new ArrayList<Products>();
		try {
			var st=conn.createStatement();
			var rs=st.executeQuery(querya);
			while(rs.next()) {
				var p=new Products(rs.getInt(1), rs.getString(2), rs.getFloat(3));
				lsp.add(p);
			}
			setCounter(lsp.size());
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return lsp;
	}

	public int getCounter() {
		return counter;
	}

	public void setCounter(int counter) {
		this.counter = counter;
	}
	
	public List<Dish> retDishes(){
		List<Dish> dList=new ArrayList<Dish>();
		try {
			var st=conn.createStatement();
			var rs=st.executeQuery(queryb);
			while(rs.next()) {
				var p=new Dish(rs.getInt(1),rs.getInt(2), rs.getInt(3));
				dList.add(p);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return dList;
	}
	
}
