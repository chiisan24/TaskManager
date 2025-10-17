

public class CompletedTask  extends Task {
	boolean isCompleted;
	
	CompletedTask(String title, String deadline){
		super(title,deadline);
		this.isCompleted = false;
		
	}
	void Completed() {
		isCompleted = true;
	}
	
	void showTask() {
		super.showTask();
		System.out.println("完了状況: " + (isCompleted ? "完了" : "未完了"));
	}
	

}
