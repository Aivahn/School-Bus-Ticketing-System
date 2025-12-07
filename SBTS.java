import java.util.Scanner;

public class SBTS{
	public static void main(String[] args) {
	Scanner in = new Scanner(System.in);
	
	driver su = new driver();
	boolean val=false;
	System.out.println("\nSign-Up!\n");
	while(!val){
		System.out.println("Firstname and Lastname needs to be Uppercase on first letters\nand needs to have spacing to seperate firstname and lastname\n");
		System.out.println("Enter your Full Name");
		val=su.setName(in.nextLine());
		}
	val=false;
	while(!val){
		System.out.println("\nContact Number should be in Philippine Format\n");
		System.out.print("Enter Contact Number: ");
		val=su.setContactno(in.nextLine());
		}
	val=false;
	while(!val){
	System.out.println("\nPassword must contain both numbers and letters/special characters.");
	System.out.println("\nEnter Password");
	System.out.println("");
		val=su.setPassword(in.nextLine());
		}
int b=0;
while(b<=30){
System.out.println("\nConfirm Password");
String conpas=in.nextLine();
if (!conpas.equals(su.getPassword())){
System.out.println("\nPassword does not match!");
continue;
}
else {
System.out.println("\nYour Name: " + su.getName());
System.out.println("Your Password: " + su.getPassword());
System.out.println("Your Contact no. " + su.getContactno());
break;
}
}
int a=0;
while(a<=30) {
System.out.println("\nTo proceed Please Login");
 System.out.println("Name:");
 String name=in.nextLine();
 System.out.println("Password");
 String pass=in.nextLine();
 if (!name.equals(su.getName())){
 System.out.println("Name not found!");
 }
 else if (!pass.equals(su.getPassword())){ 
 System.out.println("Incorrect Password!");
 }
 else {
 System.out.println("\nSuccessfully login");
 break;
 }	
 }
 TicketInfo ticket1 = new TicketInfo();
 StringBuilder sb1 = new
 StringBuilder("\n*****************************************************\n***********  SCHOOL BUS TICKETING SYSTEM  ***********\n*****************************************************\n***          Origin|::: :::|Destination|::|Fare   ***\n***      [1] Lucinda    to  CityWalk       20php  ***\n***      [2] SanIsidro  to  Citywalk       15php  ***\n***      [3] CityWalk   to  Lucinda        20php  ***\n***      [4] CityWalk   to  San Isidro     15php  ***\n***      [5] Cancel                               ***\n*****************************************************\n*****************************************************\n\nSTUDENTS WITH DISABILITY have 3.00 PHP DISCOUNT!!!\n");
 System.out.println(ticket1.builder(sb1));
 
  int ticket = 0;
  boolean isRunning = true;
  while (isRunning){
  TicketInfo date = new TicketInfo(1);

  paswitdisc price1 = new paswitdisc(2);
  price1.setStuPwdSen(0, 17);
  price1.setStuPwdSen(1, 12);
  paswitdisc ticketinf3 = new paswitdisc("Citywalk", "Lucinda");
  paswitdisc ticketinf4 = new paswitdisc("Citywalk", "SanIsidro");
  
  paswitoutdisc price2 = new paswitoutdisc(2);
  price2.setRegular(0, 20);
  price2.setRegular(1, 15);
  paswitoutdisc ticketinf1 = new paswitoutdisc("Lucinda", "CityWalk");
  paswitoutdisc ticketinf2 = new paswitoutdisc("SanIsidro", "Citywalk");
  
  TicketInfo design1 = new TicketInfo();
  StringBuilder des1 = new
  StringBuilder("Here's Your Ticket\n\n*****************************\n****  SCHOOL BUS TICKET  ****\n*****************************");
  
  TicketInfo design2 = new TicketInfo();
  StringBuilder des2 = new
  StringBuilder("\nKeep Ticket For Inspection!\n               THANK YOU :)\n*****************************\n*****************************\n");
	  
  TicketInfo ticket3 = new TicketInfo();
  StringBuilder sb3 = new
  StringBuilder("\n***********************************\n** SCHOOL BUS TICKETING SYSTEM   **\n***********************************\n**          A Student            **\n**        Senior Citizen         **\n**   A Person With Disability    **\n***********************************\n***********************************\n\nPWD, STUDENT, & SENIOR CITIZEN have 3.00 PHP DISCOUNT!!!\nAre You One of the Following? [y/n]");

  TicketInfo ticket2 = new TicketInfo();
  StringBuilder sb2 = new
  StringBuilder("\n*********************************\n** SCHOOL BUS TICKETING SYSTEM **\n*********************************\n**      [1] Buy Ticket         **\n**      [2] Back               **\n**      [3] Exit               **\n*********************************\n*********************************\n\nPWD, STUDENT, & SENIOR CITIZEN have 3.00 PHP DISCOUNT!!!\n");
  
  String deci1=in.nextLine();
    if("2".equals(deci1)){
	System.out.println("\nYour origin is " + ticketinf2.getOrigin() + "\nYour destination is " + ticketinf2.getDestination() + "\n\nPLEASE CHOOSE!");
		System.out.println(ticket2.builder(sb2));
		String deci2=in.nextLine();
 if ("3".equals(deci2)){
	 System.exit(0);
 }
 else if ("2".equals(deci2)){
	 System.out.println(sb1.toString());
 }
 else if ("1".equals(deci2)){
	  System.out.println("\nYour origin is " + ticketinf2.getOrigin() + "\nYour destination is " + ticketinf2.getDestination() + "\n\nPLEASE CHOOSE!");
 	  System.out.println(sb3.toString());
          String deci3=in.nextLine();
	  if ("y".equalsIgnoreCase(deci3)){
		System.out.println("What is your budget?");
		int fare=in.nextInt();
  		if (12 <= fare) {
		int minus = fare - 12;
	  String drivername = String.valueOf(su.getName());
	  System.out.println(des1.toString());
	  System.out.println("Ticket No. " + ticket);
	  System.out.println("Bus no. 01\n");
	  System.out.println("Driver: " + drivername);
	  System.out.println("Contact no. " + su.getContactno());
	  System.out.println("");
	  System.out.println(date.getFormattedDate());
	  System.out.println("Route " + ticketinf2.getOrigin() + " to " + ticketinf2.getDestination());
	  System.out.println("Origin           " + ticketinf2.getOrigin());
	  System.out.println("Destination      " + ticketinf2.getDestination());
	  System.out.println("WITH DISCOUNT!!");
	  System.out.print("Total Price PHP ");
	  price1.getStuPwdSen(1);
	  System.out.println("A total change of " + minus + " PHP");
	  System.out.println(des2.toString());
	  System.out.println(sb1.toString());
  }else {
	    System.out.println(sb1.toString());
	    System.out.println("\nYour budget does not meet the standard price!\n");
  }
	}
	   else if ("n".equalsIgnoreCase(deci3)){
		System.out.println("What is your budget?");
		int fare=in.nextInt();
  		if (15 <= fare) {
	  	int minus = fare - 15;
	   String drivername = String.valueOf(su.getName());
	   System.out.println(des1.toString());
	   System.out.println("Ticket No. " + ticket);
	   System.out.println("Bus no. 01\n");
	   System.out.println("Driver: " + drivername);
	   System.out.println("Contact no. " + su.getContactno());
	   System.out.println("");
	   System.out.println(date.getFormattedDate());
	   System.out.println("Route " + ticketinf2.getOrigin() + " to " + ticketinf2.getDestination());
	   System.out.println("Origin           " + ticketinf2.getOrigin());
	   System.out.println("Destination      " + ticketinf2.getDestination());
	   System.out.println("NO DISCOUNT");
	   System.out.print("Total Price PHP ");
	   price2.getRegular(1);
           System.out.println("A total change of " + minus + " PHP");
	   System.out.println(des2.toString());	 
	   System.out.println(sb1.toString());
  }else {
	    System.out.println(sb1.toString());
	    System.out.println("\nYour budget does not meet the standard price!\n");
  } 
  }
  }
  }
  if("1".equals(deci1)){
	System.out.println("\nYour origin is " + ticketinf1.getOrigin() + "\nYour destination is " + ticketinf1.getDestination() + "\n\nPLEASE CHOOSE!");
		System.out.println(ticket2.builder(sb2));
		String deci2=in.nextLine();
 if ("3".equals(deci2)){
	 System.exit(0);
 }
 else if ("2".equals(deci2)){
	 System.out.println(sb1.toString());
 }
 else if ("1".equals(deci2)){
	  System.out.println("\nYour origin is " + ticketinf1.getOrigin() + "\nYour destination is " + ticketinf1.getDestination() + "\n\nPLEASE CHOOSE!");
 	  System.out.println(sb3.toString());
          String deci3=in.nextLine();
	  if ("y".equalsIgnoreCase(deci3)){
		System.out.println("What is your budget?");
		int fare=in.nextInt();
  		if (17 <= fare) {
		int minus = fare - 17;
	  String drivername = String.valueOf(su.getName());
	  System.out.println(des1.toString());
	  System.out.println("Ticket No. " + ticket);
	  System.out.println("Bus no. 01\n");
	  System.out.println("Driver: " + drivername);
	  System.out.println("Contact no. " + su.getContactno());
	  System.out.println("");
	  System.out.println(date.getFormattedDate());
	  System.out.println("Route " + ticketinf1.getOrigin() + " to " + ticketinf1.getDestination());
	  System.out.println("Origin           " + ticketinf1.getOrigin());
	  System.out.println("Destination      " + ticketinf1.getDestination());
	  System.out.println("WITH DISCOUNT!!");
	  System.out.print("Total Price PHP ");
	  price1.getStuPwdSen(0);
	  System.out.println("A total change of " + minus + " PHP");
	  System.out.println(des2.toString());
	  System.out.println(sb1.toString());
  }else {
	    System.out.println(sb1.toString());
		System.out.println("\nYour budget does not meet the standard price!\n");
  }
	}
	   else if ("n".equalsIgnoreCase(deci3)){
		System.out.println("What is your budget?");
		int fare=in.nextInt();
  		if (20 <= fare) {
	  	int minus = fare - 20;
	   String drivername = String.valueOf(su.getName());
	   System.out.println(des1.toString());
	   System.out.println("Ticket No. " + ticket);
	   System.out.println("Bus no. 01\n");
	   System.out.println("Driver: " + drivername);
	   System.out.println("Contact no. " + su.getContactno());
	   System.out.println("");
	   System.out.println(date.getFormattedDate());
	   System.out.println("Route " + ticketinf1.getOrigin() + " to " + ticketinf1.getDestination());
	   System.out.println("Origin           " + ticketinf1.getOrigin());
	   System.out.println("Destination      " + ticketinf1.getDestination());
	   System.out.println("NO DISCOUNT");
	   System.out.print("Total Price PHP ");
	   price2.getRegular(0);
           System.out.println("A total change of " + minus + " PHP");
	   System.out.println(des2.toString());	 
	   System.out.println(sb1.toString());
  }else {
	    System.out.println(sb1.toString());
            System.out.println("\nYour budget does not meet the standard price!\n");
  } 
  }
  }
  }
  if("3".equals(deci1)){
	System.out.println("\nYour origin is " + ticketinf3.getOrigin() + "\nYour destination is " + ticketinf3.getDestination() + "\n\nPLEASE CHOOSE!");
		System.out.println(ticket2.builder(sb2));
		String deci2=in.nextLine();
 if ("3".equals(deci2)){
	 System.exit(0);
 }
 else if ("2".equals(deci2)){
	 System.out.println(sb1.toString());
 }
 else if ("1".equals(deci2)){
	 System.out.println("\nYour origin is " + ticketinf3.getOrigin() + "\nYour destination is " + ticketinf3.getDestination() + "\n\nPLEASE CHOOSE!");
 	  System.out.println(sb3.toString());
      String deci3=in.nextLine();
	  if ("y".equalsIgnoreCase(deci3)){
		System.out.println("What is your budget?");
		int fare=in.nextInt();
  		if (17 <= fare) {
		int minus = fare - 17;
	  String drivername = String.valueOf(su.getName());
	  System.out.println(des1.toString());
	  System.out.println("Ticket No. " + ticket);
	  System.out.println("Bus no. 01\n");
	  System.out.println("Driver: " + drivername);
	  System.out.println("Contact no. " + su.getContactno());
	  System.out.println("");
	  System.out.println(date.getFormattedDate());
	  System.out.println("Route " + ticketinf3.getOrigin() + " to " + ticketinf3.getDestination());
	  System.out.println("Origin           " + ticketinf3.getOrigin());
	  System.out.println("Destination      " + ticketinf3.getDestination());
	  System.out.println("WITH DISCOUNT!!");
	  System.out.print("Total Price PHP ");
	  price1.getStuPwdSen(0);
	  System.out.println("A total change of " + minus + " PHP");
	  System.out.println(des2.toString());
	  System.out.println(sb1.toString());
  }else {
	    System.out.println(sb1.toString());
	    System.out.println("\nYour budget does not meet the standard price!\n");
  }
	}
	   else if ("n".equalsIgnoreCase(deci3)){
		System.out.println("What is your budget?");
		int fare=in.nextInt();
  		if (20 <= fare) {
	  	int minus = fare - 20;
	   String drivername = String.valueOf(su.getName());
	   System.out.println(des1.toString());
	   System.out.println("Ticket No. " + ticket);
	   System.out.println("Bus no. 01\n");
	   System.out.println("Driver: " + drivername);
	   System.out.println("Contact no. " + su.getContactno());
	   System.out.println("");
	   System.out.println(date.getFormattedDate());
	   System.out.println("Route " + ticketinf3.getOrigin() + " to " + ticketinf3.getDestination());
	   System.out.println("Origin           " + ticketinf3.getOrigin());
	   System.out.println("Destination      " + ticketinf3.getDestination());
	   System.out.println("NO DISCOUNT");
	   System.out.print("Total Price PHP ");
	   price2.getRegular(0);
      	   System.out.println("A total change of " + minus + " PHP");
	   System.out.println(des2.toString());	 
	   System.out.println(sb1.toString());
  }else {
	    System.out.println(sb1.toString());
            System.out.println("\nYour budget does not meet the standard price!\n");
  } 
  }
  }
  }
  if("4".equals(deci1)){
	System.out.println("\nYour origin is " + ticketinf4.getOrigin() + "\nYour destination is " + ticketinf4.getDestination() + "\n\nPLEASE CHOOSE!");
		System.out.println(ticket2.builder(sb2));
		String deci2=in.nextLine();
 if ("3".equals(deci2)){
	 System.exit(0);
 }
 else if ("2".equals(deci2)) {
	 System.out.println(sb1.toString());
 }
 else if ("1".equals(deci2)){
	 System.out.println("\nYour origin is " + ticketinf4.getOrigin() + "\nYour destination is " + ticketinf4.getDestination() + "\n\nPLEASE CHOOSE!");
 	 System.out.println(sb3.toString());
      String deci3=in.nextLine();
	  if ("y".equalsIgnoreCase(deci3)){
		System.out.println("What is your budget?");
		int fare=in.nextInt();
  		if (12 <= fare) {
		int minus = fare - 12;
	  String drivername = String.valueOf(su.getName());
	  System.out.println(des1.toString());
	  System.out.println("Ticket No. " + ticket);
	  System.out.println("Bus no. 01\n");
	  System.out.println("Driver: " + drivername);
	  System.out.println("Contact no. " + su.getContactno());
	  System.out.println("");
	  System.out.println(date.getFormattedDate());
	  System.out.println("Route " + ticketinf4.getOrigin() + " to " + ticketinf4.getDestination());
	  System.out.println("Origin           " + ticketinf4.getOrigin());
	  System.out.println("Destination      " + ticketinf4.getDestination());
	  System.out.println("WITH DISCOUNT!!");
	  System.out.print("Total Price PHP ");
	  price1.getStuPwdSen(1);
	  System.out.println("A total change of " + minus + " PHP");
	  System.out.println(des2.toString());
	  System.out.println(sb1.toString());
  }else {
	    System.out.println(sb1.toString());
	    System.out.println("\nYour budget does not meet the standard price!\n");
  }
	}
	   else if ("n".equalsIgnoreCase(deci3)){
		System.out.println("What is your budget?");
		int fare=in.nextInt();
  		if (15 <= fare) {
	  	int minus = fare - 15;
	   String drivername = String.valueOf(su.getName());
	   System.out.println(des1.toString());
	   System.out.println("Ticket No. " + ticket);
	   System.out.println("Bus no. 01\n");
	   System.out.println("Driver: " + drivername);
	   System.out.println("Contact no. " + su.getContactno());
	   System.out.println("");
	   System.out.println(date.getFormattedDate());
	   System.out.println("Route " + ticketinf4.getOrigin() + " to " + ticketinf4.getDestination());
	   System.out.println("Origin           " + ticketinf4.getOrigin());
	   System.out.println("Destination      " + ticketinf4.getDestination());
	   System.out.println("NO DISCOUNT");
	   System.out.print("Total Price PHP ");
	   price2.getRegular(1);
           System.out.println("A total change of " + minus + " PHP");
	   System.out.println(des2.toString());
	   System.out.println(sb1.toString());	 
  }else {
	    System.out.println(sb1.toString());
	    System.out.println("\nYour budget does not meet the standard price!\n");
  } 
  }
  }
  }
  if("5".equals(deci1)){
	  System.exit(0);
  }
  ticket++;}
  }
  }
