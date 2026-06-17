package LIBRARY.mvc.model;

/**
 * Class Book: Model/Service trong mo hinh MVC: luu du lieu va xu ly nghiep vu thu vien.
 */
public class Book {
	private String idBook;
	private String title;
	private String author;
	private String category;
	private boolean status;
	private double price;
	private int year; // Nam xuat ban, dung khi can hien thi thong tin sach.

	/**
	 * Constructor khoi tao doi tuong Book va gan cac phu thuoc/du lieu ban dau.
	 */
	public Book(String idBook, String title, String author, String category, boolean status) {
		super();
		this.idBook = idBook;
		this.title = title;
		this.author = author;
		this.category = category;
		this.status = status;
	}

	/**
	 * Constructor khoi tao doi tuong Book va gan cac phu thuoc/du lieu ban dau.
	 */
	public Book(String idBook, String title, String author, String category, boolean status, double price, int year) {
		this(idBook, title, author, category, status);
		this.price = price;
		this.year = year;
	}

	/**
	 * Tra ve gia tri/thong tin dang duoc luu trong doi tuong.
	 */
	public String getIdBook() {
		return idBook;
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
	public String getAuthor() {
		return author;
	}

	/**
	 * Tra ve gia tri/thong tin dang duoc luu trong doi tuong.
	 */
	public String getCategory() {
		return category;
	}

	// true = con sach trong thu vien, false = sach dang duoc muon.
	public boolean isStatus() {
		return status;
	}

	/**
	 * Cap nhat gia tri hoac chien luoc de doi tuong su dung ve sau.
	 */
	public void setStatus(boolean status) {
		this.status = status;
	}

	/**
	 * Tra ve gia tri/thong tin dang duoc luu trong doi tuong.
	 */
	public double getPrice() {
		return price;
	}

	/**
	 * Tra ve gia tri/thong tin dang duoc luu trong doi tuong.
	 */
	public int getYear() {
		return year;
	}

	// Tra ve chuoi thong tin de View quyet dinh cach hien thi, khong in console trong Model.
	public String getDisplayInfo() {
		StringBuilder builder = new StringBuilder();
		builder.append("Ma sach: ").append(idBook).append("\n");
		builder.append("Ten sach: ").append(title).append("\n");
		builder.append("Tac gia: ").append(author).append("\n");
		builder.append("The loai sach: ").append(category).append("\n");
		builder.append("Trang thai sach: ").append(status ? "Co san" : "Dang duoc muon");
		return builder.toString();
	}

	/**
	 * Thuc hien mot buoc xu ly rieng cua class nay trong luong chuong trinh.
	 */
	@Override
	public String toString() {
		return "idBook=" + idBook + ", title=" + title + ", author=" + author + ", category=" + category
				+ ", status=" + status;
	}
}
