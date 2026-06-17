package LIBRARY.strategy;

import java.util.List;

import LIBRARY.mvc.model.Book;

/**
 * Interface SearchStrategy: Thanh phan Strategy: tach thuat toan de co the thay doi hanh vi linh hoat.
 */
public interface SearchStrategy {
	/**
	 * Khai bao hop dong/phuong thuc search ma class trien khai phai dinh nghia.
	 */
	List<Book> search(List<Book> books, String keyword);
}
