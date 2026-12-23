package tutorial5;

interface Question {
	void question();
}
class Answer implements Question {
	@Override
	public void question() {
		System.out.println("This is a question");
	}
}

public class q1{
	public void answer(Question question) {
		System.out.println("Answering the question.");
	}
}