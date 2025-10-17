
public class Task {
	String title;
	String deadline;
	int priority; // 1=低, 2=中, 3=⾼ 
	
	void showTask() {
		System.out.println("【タスク】"+title+"/　締め切り："+ deadline+"/　優先度："+priority+"");

	}
	
	Task(String title, String deadline, int priority){
		this.title = title;
		this.deadline = deadline;
		this.priority =priority;
	}
	Task(){
		this.title = "未設定";
		this.deadline = "未定";
		this.priority =-1;
		
	}
	Task(String title){
		this.title = title;
		this.deadline = "未定";
		this.priority =-1;
		
	}
	Task(int priority){
		this.title = "未設定";
		this.deadline = "未定";
		this.priority =priority;
		
	}
	Task(String title, int priority){
		this.title = title;
		this.deadline = "未定";
		this.priority =priority;
		
	}
	Task(String title, String deadline){
		this.title = title;
		this.deadline = deadline;
		this.priority =-1;
		
	}
	

}
