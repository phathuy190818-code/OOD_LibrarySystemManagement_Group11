package LIBRARY.strategy;

import java.util.ArrayList;
import java.util.List;

import LIBRARY.mvc.model.Book;

/**
 * Class CategoryStrategy: Thanh phan Strategy: tach thuat toan de co the thay doi hanh vi linh hoat.
 */
public class CategoryStrategy implements SearchStrategy {
	/**
	 * Tim sach theo Strategy hien tai nhu tu khoa, tac gia hoac the loai.
	 */
	@Override
	public List<Book> search(List<Book> books, String keyword) {
		List<Book> result = new ArrayList<Book>();
		String normalizedKeyword = keyword == null ? "" : keyword.toLowerCase();

		for (int i = 0; i < books.size(); i++) {
			Book book = books.get(i);
			if (book.getCategory().toLowerCase().contains(normalizedKeyword)) {
				result.add(book);
			}
		}
		return result;
	}
}
