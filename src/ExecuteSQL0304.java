public class ExecuteSQL0304 {
	public static void main(String[] args) {
		// 登録する商品情報をProductBeanにまとめる
		ProductBean product = new ProductBean("F-102", "キウイ", 1580);

		OrderControlDBAccess db = new OrderControlDBAccess();

		int count = db.createProduct(product);

		System.out.println("登録件数：" + count + "件");
	}
}