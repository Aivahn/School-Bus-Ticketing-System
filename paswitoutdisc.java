public class paswitoutdisc extends TicketInfo{
private int[] regular;
 
//array size in the main class would be 2
public paswitoutdisc(int arrSize){
 regular = new int[arrSize];
}

public void setRegular(int noreduce, int nodiscount){
	regular[noreduce] = nodiscount;
}

public void getRegular(int noreduce) {
	System.out.println(regular[noreduce]);
}

public paswitoutdisc(String orig, String destin){
 super(orig, destin);
}
}