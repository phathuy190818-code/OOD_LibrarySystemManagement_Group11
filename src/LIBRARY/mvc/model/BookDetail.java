package LIBRARY.mvc.model;

/**
 * Class BookDetail: Model/Service trong mo hinh MVC: luu du lieu va xu ly nghiep vu thu vien.
 */
public class BookDetail {
	private String id;
	private String title;
	private int quantity;
	private String author;
	private String category;
	private double price;

	/**
	 * Constructor khoi tao doi tuong BookDetail va gan cac phu thuoc/du lieu ban dau.
	 */
	public BookDetail(String id, String title, int quantity, String author, String category, double price) {
		this.id = id;
		this.title = title;
		this.quantity = quantity;
		this.author = author;
		this.category = category;
		this.price = price;
	}

	/**
	 * Tra ve gia tri/thong tin dang duoc luu trong doi tuong.
	 */
	public String getId() {
		return id;
	}

	/**
	 * Tra ve gia tri/thong tin dang duoc luu trong doi tuong.
	 */
	public String getTitle() {
		return title;
	}

	/**
	 * Tra ve gia tri/thong tin dang duoc luu trong doi tuong.
	 */
	public int getQuantity() {
		return quantity;
	}

	/**
	 * Tra ve gia tri/thong tin dang duoc luu trong doi tuong.
	 */
	public String getAuthor() {
		return author;
	}

	/**
	 * Tra ve gia tri/thong tin dang duoc luu trong doi tuong.
	 */
	public String getCategory() {
		return category;
	}

	/**
	 * Tra ve gia tri/thong tin dang duoc luu trong doi tuong.
	 */
	public double getPrice() {
		return price;
	}

	// Tra ve chuoi chi tiet de View hien thi bang Swing thay vi in ra console.
	public String getDisplayDetail() {
		StringBuilder builder = new StringBuilder();
		builder.append("ID: ").append(id).append("\n");
		builder.append("Ten sach: ").append(title).append("\n");
		builder.append("Tac gia: ").append(author).append("\n");
		builder.append("The loai: ").append(category).append("\n");
		builder.append("Gia: ").append(price).append("\n");
		builder.append("So luong: ").append(quantity).append("\n");
		builder.append("Trang thai: ").append(quantity > 0 ? "Co san" : "Het sach");
		return builder.toString();
	}
}
