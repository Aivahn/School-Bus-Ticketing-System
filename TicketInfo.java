import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class TicketInfo {
private String origin;
private String destination;
private int cost;
private String choice;
public LocalDateTime obj = LocalDateTime.now();
public DateTimeFormatter mobj = DateTimeFormatter.ofPattern("MM-dd-yyyy HH:mm:ss");
private String formattedDate;

public TicketInfo(int cost){
 this.formattedDate = obj.format(mobj);
 }

public TicketInfo(){
	choice="";
}
public String builder(StringBuilder sb){
	sb.append("\nPlease Choose");
	return sb.toString();
}
public TicketInfo(String orig, String destin, int cost, String formattedDate){
 this.origin = orig;
 this.destination = destin;
 this.cost = cost;
 this.formattedDate = obj.format(mobj);
 }
 
public TicketInfo(String orig, String destin){
 this.origin = orig;
 this.destination = destin;
 }
 
 
public String getOrigin() {
	return origin;
}

public void setOrgin(String origin) {
	this.origin = origin;
}
public String getDestination() {
	return destination;
}

public void setDestination(String destination) {
	this.destination = destination;
		}
public int getCost() {
	return cost;
}

public void setCost(int cost) {
	this.cost = cost;
}

public  void setFormattedDate(String formattedDate) {
	this.formattedDate = formattedDate;
}

public String getFormattedDate() {
	return formattedDate;
}
	}