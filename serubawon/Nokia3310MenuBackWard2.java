import java.util.Scanner;
public class Nokia3310MenuBackWard2 {
	public static void main(String[] args) {

Scanner inputCollector = new Scanner(System.in);

	int mainMenuChoice;
		do {

		String mainMenu = """
Welcome to Nokia3310Menu Service				 
 1  Phone Book
 2  Messages
 3  Chat
 4  call Register
 5  Tones
 6  Setting
 7  Call Divert
 8  Games
 9  Calculator
 10  Reminders
 11  Clock
 12  Profiles
 13  SIM Services
 0  exit
""";		

		System.out.println(mainMenu);
		 mainMenuChoice = inputCollector.nextInt();

		switch(mainMenuChoice){


		case 1 : System.out.println("Phone Book");

			int phoneBookMenuChoice;

			do {
			 
			String phoneBookMenu = """
 1  Search
 2  Service Nos
 3  Add name
 4  Erase
 5  Edit
 6  Assign tone
 7  Send b'card
 8  Options
 9  Speed dials
 10  Voice tages
 0  exit
 """;
 				System.out.println(phoneBookMenu);
 				 phoneBookMenuChoice = inputCollector.nextInt();

				switch(phoneBookMenuChoice) {
					case 1 : System.out.println("Search"); break;
					case 2 : System.out.println("Services Nos"); break;
					case 3 : System.out.println("Add name"); break;
					case 4 : System.out.println("Erase"); break;
					case 5 : System.out.println("Edit"); break;
					case 6 : System.out.println("Assign tone"); break;
					case 7 : System.out.println("Send b'card"); break;
					case 8 : System.out.println("Options"); 

						int optionMenuChoice;
							do {
						
						String optionMenu = """
1. Type of view
2. Memory status
0. exit
""";

							System.out.println(optionMenu);
				 			optionMenuChoice = inputCollector.nextInt();

				 			switch(optionMenuChoice) {
					 			case 1 : System.out.println("Type of view"); break;
					 			case 2 : System.out.println("Memory status"); break;
					 			default : System.out.println("not valid"); 
				 			}
							
								}while(optionMenuChoice != 0);


						break;
					case 9 : System.out.println("Speed dials"); break;
					case 10 : System.out.println("Voice tages"); break;
					default : System.out.println("not valid"); 			
					}
					
						}while(phoneBookMenuChoice != 0);
							
				break;
		case 2 : System.out.println("Messages");
	
			int messagesMenuChoice;
				do {
			String messagesMenu = """
1. Write messages
2. Inbox
3. Outbox
4. Picture message
5. Templates
6. Smileys
7. Messages settings
8. info service
9. voice mainbox number
10. Sevice command editor
0. exit
""";
		
			System.out.println(messagesMenu);
 			messagesMenuChoice = inputCollector.nextInt();

			switch(messagesMenuChoice){
				case 1 : System.out.println("Write Messages"); break;
				case 2 : System.out.println("Inbox"); break;
				case 3 : System.out.println("Outbox"); break;
				case 4 : System.out.println("Picture Message"); break;
				case 5 : System.out.println("Templates"); break;
				case 6 : System.out.println("Smileys"); break;
				case 7 : System.out.println("Messages Settings");


					int messagesSettingsMenuChoice;
						do {	
					String messagesSettingsMenu = """
1. Set 1
2. Common 
0. exit
""";				System.out.println(messagesSettingsMenu);
		 		messagesSettingsMenuChoice = inputCollector.nextInt();

		 			switch(messagesSettingsMenuChoice) {
						case 1 : System.out.println("set 1"); 

							int set1MenuChoice;
								do {
							String set1Menu = """

1. Message centre number
2. Messages sent as 
3. Message validity
0. exit
""";

							System.out.println(set1Menu);
					 		set1MenuChoice = inputCollector.nextInt();

					 		switch(set1MenuChoice){
								case 1 : System.out.println("Messages centre number"); break;
								case 2 : System.out.println("Messages sent as"); break;
								case 3 : System.out.println("Message validity"); break;
								default : System.out.println("not valid");
							}

								}while(set1MenuChoice != 0);
							break;
					 	case 2 : System.out.println("Common"); 
							   int commonMenuChoice;
								do {
								
					 		String commonMenu = """

1. Delivery reports
2. Reply via same centre
3. Character support
0. exits
"""; 
		
							System.out.println(commonMenu);
							commonMenuChoice = inputCollector.nextInt();

							switch(commonMenuChoice){
								case 1 : System.out.println("Delivery reports"); break;
								case 2 : System.out.println("Reply via same centre"); break;
								case 3 : System.out.println("Character support"); break;
								default : System.out.println("not valid");
							}
								}while(commonMenuChoice != 0);

							
							break;
						default : System.out.println("not valid");	
						}

							}while(messagesSettingsMenuChoice != 0);
				 		break;
					case 8 : System.out.println("info service"); break;
					case 9 : System.out.println("Voice mainbox number"); break;
					case 10 : System.out.println("Service command editor"); break;		
 				}

					}while(messagesMenuChoice != 0);

 			break;
		case 3 : System.out.println("Chat"); break;
		case 4 : System.out.println("Call Register"); 
				String callRegisterMenu = """	
1. Missed call
2. Recieved calls
3. Dialled number
4. Erase recent call lists
5. Show call duration
6. Show call cost
7. call cost settings
8. prepaid credit
""";
				System.out.println(callRegisterMenu);
				int callRegisterMenuChoice = inputCollector.nextInt();

				switch(callRegisterMenuChoice){
					case 1 : System.out.println("Missed call"); break;
					case 2 : System.out.println("Recieved calls"); break;
					case 3 : System.out.println("Dialled number"); break;
					case 4 : System.out.println("Erase recent call lists"); break;
					case 5 : System.out.println("Show call duration"); 
						String showCallDurationMenu = """
1. Last call duration
2. All calls duration
3. Recieved calls duration
4. dialled calls duration
5. cleared timer
""";
						System.out.println(showCallDurationMenu);
						int showCallDurationMenuChoice = inputCollector.nextInt();

						switch(showCallDurationMenuChoice){
							case 1 : System.out.println("Last call duration"); break;
							case 2 : System.out.println("All calls duration"); break;
							case 3 : System.out.println("Recieved calls duration"); break;
							case 4 : System.out.println("Dialled calls duration"); break;
							case 5 : System.out.println("cleared timer"); break;
							default : System.out.println("not valid");
							}
						break;
					case 6 : System.out.println("Show call cost"); 
							String showCallCostMenu = """
1. Show last call cost
2. All calls cost
3. Clear counters
""";
							System.out.println(showCallCostMenu);
							int showCallCostMenuChoice = inputCollector.nextInt();
							switch(showCallCostMenuChoice){
							case 1 : System.out.println("show last call cost"); break;
							case 2 : System.out.println("All calls cost"); break;
							case 3 : System.out.println("Clear counters"); break;
							default : System.out.println("not valid");
							}
						break;
					case 7 : System.out.println("Call cost settings"); 
							String callCostSettingsMenu = """
1. Call cost limit
2. Show cost in
""";
							System.out.println(callCostSettingsMenu);
							int callCostSettingsMenuChoice = inputCollector.nextInt();
							switch(callCostSettingsMenuChoice){
							case 1 : System.out.println("Call cost limit"); break;
							case 2 : System.out.println("Show cost in"); break;
							default : System.out.println("not valid");
							}
						break;
					case 8 : System.out.println("Prepaid credit"); break;
					default : System.out.println("not valid");
				}
			break;
		case 5 : System.out.println("Tones");
				String tonesMenu = """
1. Ringig tone
2. Ringing volume
3. Incoming call alert
4. Composer
5. Messages alert tone
6. Keypad tone
7. Warning and game tones
8. Vibrating alert
9. Screen saver
""";
				System.out.println(tonesMenu);
				int tonesMenuChoice = inputCollector.nextInt();
				switch(tonesMenuChoice){
					case 1 : System.out.println("Ringig tone"); break;
					case 2 : System.out.println("Ringig volume"); break;
					case 3 : System.out.println("Incoming call alert"); break;
					case 4 : System.out.println("Composer"); break;
					case 5 : System.out.println("Messages alert tone"); break;
					case 6 : System.out.println("Keypad tone"); break;
					case 7 : System.out.println("Warning and game tones"); break;
					case 8 : System.out.println("Vibrating alert"); break;
					case 9 : System.out.println("Screen saver"); break;
					default : System.out.println("not valid");
				}
		 break;
		case 6 : System.out.println("Settings");
				String settingMenu = """
1. Call setting
2. Phone setting
3. Security setting
4. Restore factory settings
""";
				System.out.println(settingMenu);
				int settingMenuChoice = inputCollector.nextInt();
				switch(settingMenuChoice){
					case 1 : System.out.println("Call setting");
							String callSettingMenu = """
1. Automatic redial
2. Speed dialling
3. call waiting option
4. Own number sending
5. Phone line in use
6. Automatic answer
""";
				System.out.println(callSettingMenu);
				int callSettingMenuChoice = inputCollector.nextInt();
				switch(callSettingMenuChoice){
					case 1 : System.out.println("Automatic redial"); break;
					case 2 : System.out.println("Speed dialling"); break;
					case 3 : System.out.println("call waiting option"); break;
					case 4 : System.out.println("Own number sending"); break;
					case 5 : System.out.println("Phone line in use"); break;
					case 6 : System.out.println("Automatic answer"); break;
					default : System.out.println("not valid");
						}
					break;
				case 2 : System.out.println("Phone setting");
						String phoneSettingMenu = """
1. Language
2. Cell info display
3. Welcome note
4. Network selection
5. Light
6. Comfirm SIM service action
""";
				System.out.println(phoneSettingMenu);
				int phoneSettingMenuChoice = inputCollector.nextInt();
				switch(phoneSettingMenuChoice){
					case 1 : System.out.println("Language"); break;
					case 2 : System.out.println("Cell info display"); break;
					case 3 : System.out.println("Welcome note"); break;
					case 4 : System.out.println("Network selection"); break;
					case 5 : System.out.println("Light"); break;
					case 6 : System.out.println("Comfirm SIM service action"); break;
					default : System.out.println("not valid");
				}
					 break;
				case 3 : System.out.println("Security setting");
							String securitySettingMenu = """
1. Pin code request
2. Call barring service
3. Fixed dialling
4. closed user group
5. Phone security
6. Change access code
""";
				System.out.println(securitySettingMenu);
				int securitySettingMenuChoice = inputCollector.nextInt();
				switch(securitySettingMenuChoice){
					case 1 : System.out.println("Pin code request"); break;
					case 2 : System.out.println("Call barring service"); break;
					case 3 : System.out.println("Fixed dialling"); break;
					case 4 : System.out.println("closed user group"); break;
					case 5 : System.out.println("Phone security"); break;
					case 6 : System.out.println("Change access code"); break;
					default : System.out.println("not valid");
 				}
					 break;
				case 4 : System.out.println("Restore factory settings"); break;
				default : System.out.println("not valid");
				}
		 break;
		case 7 : System.out.println("Call Divert"); break;
		case 8 : System.out.println("Games"); break;
		case 9 : System.out.println("Calculator"); break;
		case 10 : System.out.println("Reminders"); break;
		case 11 : System.out.println("Clock"); 
				String clockMenu = """
1. Alarm clock 
2. Clock settings
3. Date settings
4. Stopwatch
5. Coundown timer
6. Auto update of date and time
""";
				System.out.println(clockMenu);
				int clockMenuChoice = inputCollector.nextInt();

				switch(clockMenuChoice){
					case 1 : System.out.println("Alarm clock"); break;
					case 2 : System.out.println("Clock settings"); break;
					case 3 : System.out.println("Date settings"); break;
					case 4 : System.out.println("Stopwatch"); break;
					case 5 : System.out.println("Coundown timer"); break;
					case 6 : System.out.println("Auto update of date and time"); break;
					default : System.out.println("not valid");

				}
			break;
		case 12 : System.out.println("Profiles"); break;
		case 13 : System.out.println("SIM Services"); break;


			}
			
			} while (mainMenuChoice != 0);
		
			

		
			
	}

}