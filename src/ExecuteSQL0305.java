import java.util.ArrayList;

// ExecuteSQL0301クラスの定義
public class ExecuteSQL0305 {
	public static void main(String[] args) {
		// DAOを生成する
				OrderControlDBAccess dao = new OrderControlDBAccess();
				// DAOから商品リストを取得する
				ArrayList<Customer> list = dao.findAllCustomers();
				System.out.println("ID\tName\t\t\tTEL");
				for(Customer cust : list) {
					System.out.println(	cust.getId() + "\t" +
							cust.getName() + "\t\t\\" +
							cust.getTel());
				}
	}
}