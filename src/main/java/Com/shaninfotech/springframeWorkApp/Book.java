package Com.shaninfotech.springframeWorkApp;

import org.springframework.stereotype.Component;

@Component
public class Book {

	private Author author;

	public Book(Author author) {
		this.author = author;
	}

	public void bookDetails() {
		author.authorDetails();
		System.out.println("book Name is : java 9");
	}

}
