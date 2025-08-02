import java.util.Scanner ;
class A
{
	Scanner myobj=new Scanner (System.in);
	int accno;
	String accname;
	String name;
	long balance;
	void get()
	{
		System.out.println("\n\nEnter Account number: ");
		accno=myobj.nextInt();
		System.out.println("Enter Account Type: ");
		accname=myobj.next();
		System.out.println("Enter a Candidat name: ");
		name=myobj.next();
		System.out.println("Enter account balance: ");
		balance=myobj.nextLong();
	}
	 void showAccount() 
	    {  
	    	System.out.println("=======================");
	        System.out.println(" Account no: "+accno); 
	        System.out.println(" Holder name: "+ name);  
	        System.out.println(" Account type: "+ accname);  
	        System.out.println(" Balance of account: "+ balance);  
	        System.out.println("=======================");
	    }
}
class B extends A
{
    public void deposit()
    {
    	
    	long amt;  
        System.out.println("Enter the amount you want to deposit:  ");  
        amt = myobj.nextLong();  
        balance = balance + amt;  
  }
    public void withdrawal()
    {  
    	

        long amt;  
        System.out.print("\nEnter the amount you want to withdraw:  ");  
        amt = myobj.nextLong();  
    
        {  
            balance = balance - amt;  
            System.out.print("\nBalance after withdrawal:  " + balance);  
        }
         
    }
}
class C1 extends B
{
	void get2()
	{
   // int search;
    { 
    	
        {  
        	System.out.println("=======================");
	        System.out.println(" Account no: "+accno); 
	        System.out.println(" Holder name: "+ name);  
	        System.out.println(" Account type: "+ accname);  
	        System.out.println(" Balance of account: "+ balance);  
	        System.out.println("=======================");
            
        }  
    
       
    }
	}
}
public class BankingApp
{  
    public static void main(String arg[]) 
    {  
    	C1 b1=new C1();
        Scanner sc = new Scanner(System.in);
        int use1,pass1;
        int pass=12345,use=122;
        
        System.out.println("Enter userID: ");
        use1=sc.nextInt();
        
        System.out.println("Enter password: ");
        pass1=sc.nextInt();
        
        if( use==use1 && pass==pass1)
        {
   
        System.out.print("How many number of customers do you want to input: ");  
        int n = sc.nextInt();  
        C1 C[] = new C1[n];   
        int ch; 
        int i;
        
        while(true)
        {  
            System.out.println("\n ***Banking System Application***\n\n");  
            System.out.println("\t\t1. Enter account details \n\t\t2. Display all account details \n \t\t3. Search by Account number\n \t\t4. Deposit the amount \n \t\t5. Withdraw the amount \n \t\t6.Exit ");  
            System.out.println("\nEnter your choice: ");  
            ch = sc.nextInt();
            switch(ch)
            {
            case 1:
            {
            	for(i=0;i<n;i++)
            	{
            		 C[i] = new C1(); 
            		C[i].get();
            	}
            
            }
            break;
            
            case 2:
            	for(i=0;i<n;i++)
            {
            		 
            	C[i].showAccount();
            }
            	break;
            	
            case 3:
            {
            	
            	int s;
   			 System.out.println("Enter the id to be search: ");
   			 s=sc.nextInt();
   				for(i=0;i<n;i++)
   				{
   				if(s==C[i].accno)
   				{
   					System.out.println("\nsarching is successful \n");
   		
   					{
   					C[i].get2();
   					}
   					
   				}
   				else continue;

  				if(i==n)   			
  				{
   					System.out.println("\nsearch is unsuccessful");
   					
   				}
   				}
   			break;
            }
            case 4:
            {
            	
            	int s;
      			 System.out.println("Enter the Account number you want to deposit: ");
      			 s=sc.nextInt();
      				for(i=0;i<n;i++)
      				{
      				if(s==C[i].accno)
      				{
      					{
      					C[i].deposit();
      					}
      				}
  					else continue;

      				if(i==n)
      				{
      					System.out.println("\n no data found..");
      				}
            	break;
            }
      				break;
            }
      
            case 5:
            {
            
            	int s;
     			 System.out.println("Enter the Account number you want to Withdrawal: ");
     			 s=sc.nextInt();
     				for(i=0;i<n;i++)
     				{
     				if(s==C[i].accno)
     				{
     					System.out.println("\nsarching is successful \n");
     					{
     					C[i].withdrawal();
     					}
     					
     				}
     				else continue;

      				if(i==n)
     				{
     					System.out.println("\n no data found..");
     					
     				}
           	break;
           }
     				break;
            }
            	
            case 6:
            break;
            default:
            {
            	System.out.println("Enter correct choice: ");
           break;
            }
            }
       
        }
        }
        else
        {
        	System.out.println("Inccorect password OR userID----- ");
        }
    }
}
