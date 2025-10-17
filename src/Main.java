
public class Main {

	public static void main(String[] args) {
		Task t1 = new Task("ブロンズ","明日まで",1);
		Task t2 = new Task("ごはん","今日まで",3);
		Task t3 = new Task();
		Task t4 = new Task("デザート",4);
		Task t5 = new Task("旅行","nextyear");
		CompletedTask c1 = new CompletedTask("ごはん","明日");
		
		
		/*t1.title = "環境データベースⅠ課題";
		t1.deadline= "10 ⽉ 18 ⽇";
		t1.priority= 3;
		
		t2.title = "環境プログラミングⅠ課題";
		t2.deadline= "10 ⽉ 30 ⽇";
		t2.priority = 1;*/

		t1.showTask();
		t2.showTask();
		t3.showTask();
		t4.showTask();
		t5.showTask();
		c1.showTask();
		
		
		
	}

}
