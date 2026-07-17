class control_statements{
	public static void main(String[]args) {
		
		if(true) {
			System.out.println("if executed");
			
	
	}
		int a=9;
		int b=7;
		if(a>b) {
			System.out.println("a is greater");
	
		}
		
		int n1=5;
			if (n1>3 && n1<10) {
				System.out.println("zyz");
				System.out.println("abc");
				System.out.println("vik");
			}
			int x=7;
			if(x%3==0 || x%5==0) {
				System.out.println("yes");
			}
			boolean flag=false
					;
			if ( flag==true) {
				System.out.println("independence");
				
			}
			else{
				System.out.println("good day");
			}
			
			double acbal=12000.3;
			int amt=3000;
			if (amt<=acbal)
			{
				System.out.println("withdraw sucessful");
				acbal=acbal-amt;
			}
			else {
				System.out.println("insufficient balance");
			}
			    System.out.println("available balance"+ acbal);
}
}

