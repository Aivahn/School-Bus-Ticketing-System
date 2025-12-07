public class paswitdisc extends TicketInfo{
private int[] stuPwdSen;

//array size in the main class would be 2
public paswitdisc(int arrSize){
 stuPwdSen = new int[arrSize];
}

public void setStuPwdSen(int reduce, int discount){
	stuPwdSen[reduce] = discount;
}

public void getStuPwdSen(int reduce) {
	System.out.println(stuPwdSen[reduce]);
}

public paswitdisc(String orig, String destin){
 super(orig, destin);
}
}
 