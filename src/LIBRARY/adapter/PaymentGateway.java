package LIBRARY.adapter;

import LIBRARY.mvc.model.Customer;


 // Interface PaymentGateway: Thanh phan Adapter: chuyen loi goi cua he thong sang cong thanh toan ben ngoai.
 
public interface PaymentGateway {
	
	 // Khai bao hop dong/phuong thuc pay ma class trien khai phai dinh nghia.
	 
	boolean pay(Customer customer, double amount);
}
