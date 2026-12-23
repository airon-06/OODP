package tutorial5;
interface ReplyService{
	void sendReply(String message);
}
class Insta implements ReplyService{
	public void sendMessage(String message) {
		System.out.println("Sending message"+ message);
	}
}
public class Q5 {

}
