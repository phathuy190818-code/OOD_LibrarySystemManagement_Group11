package LIBRARY.adapter;

import LIBRARY.mvc.model.Customer;


  //Class BankPaymentGateway: Thanh phan Adapter: chuyen loi goi cua he thong sang cong thanh toan ben ngoai.
 

public class BankPaymentGateway implements PaymentGateway {
	private boolean nextResult = true;

	
	 //Cap nhat gia tri hoac chien luoc de doi tuong su dung ve sau.
	
	public void setNextResult(boolean nextResult) {
		this.nextResult = nextResult;
	}


	 //Xu ly thanh toan/tien phat lien quan den viec tra sach tre.
	
	@Override
	public boolean pay(Customer customer, double amount) {
		return customer != null && amount >= 0 && nextResult;
	}
}
