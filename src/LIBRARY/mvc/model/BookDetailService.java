package LIBRARY.mvc.model;

/**
 * Interface BookDetailService: Model/Service trong mo hinh MVC: luu du lieu va xu ly nghiep vu thu vien.
 */
public interface BookDetailService {
	/**
	 * Khai bao hop dong/phuong thuc getBookDetail ma class trien khai phai dinh nghia.
	 */
	BookDetail getBookDetail(String bookId);
}
