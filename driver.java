public class driver extends TicketInfo{
private String drivname;
private String busno;
private String contactno;
private String name;
private String password;

public driver(String orig, String destin, int cos, String formatdate, String driv, String bus){
	super(orig, destin, cos, formatdate);
 this.drivname = driv;
 this.busno = bus;
}
 String drivername = String.valueOf(name);
 public driver(){}
 public boolean setName(String name){
	 this.name=name;
	 return valname();
}
  public String getName(){
	return name;
}
 private boolean valname(){
	 int nam=0;
	 boolean whitespace=false;
	 boolean upper=false;
	 boolean val=false;
while (nam < name.length()){
 if(Character.isUpperCase(name.charAt(nam))){
	upper=true;
}
 if(Character.isWhitespace(name.charAt(nam))){
	whitespace=true;
}
++nam;
}
if (upper==true && whitespace==true) {
	val=true;
}
return val;
}
 
 public boolean setPassword(String password){
	 this.password=password;
	 return valpass();
}
 public String getPassword(){
	return password;
}

private boolean valpass(){
int pas=0;
boolean upper=false;
boolean digit=false;
boolean symbol=false;
boolean val=false;
while (pas < password.length()){
 if(Character.isUpperCase(password.charAt(pas))){
	upper=true;
}
 if(Character.isDigit(password.charAt(pas))){
	digit=true;
}
 if(Character.isLetterOrDigit(password.charAt(pas))){
	symbol=true;
}
++pas;
}
if (upper==true && digit==true && symbol==true) {
	val=true;
}
return val;
}
public boolean setContactno(String contactno){
	 this.contactno=contactno;
	 return valcontact();
}
  public String getContactno(){
	return contactno;
}

private boolean valcontact(){
int con=0;
boolean digit=false;
boolean contactlength=false;
boolean zero=false;
boolean valid=false;

while (con < contactno.length()){
	if (contactno.length() == 11){
		contactlength = true;
}
	if (Character.isDigit(contactno.charAt(con))){
		digit = true;
}
	if (contactno.startsWith("0")){
		zero = true;
}
	++con;
}
if (contactlength==true && digit==true && zero==true){
	valid = true;
}

	return valid;
}

public boolean setDrivname(String name){
	 this.drivname=drivname;
	 return valdrivname();
}
  public String getDrivname(){
	return drivname;
}
 private boolean valdrivname(){
	 int drivnam=0;
	 boolean same=false;
	 boolean val=false;
while (drivnam < drivname.length()){
	if (drivname.equals(name)){
	same = true;
}
	++drivnam;
}
	if (same==true){
	val = true;
}
	return val;
}
public String getBusno() {
	return busno;
}

public void setBusno(String busno) {
	this.busno = busno;
}
}
