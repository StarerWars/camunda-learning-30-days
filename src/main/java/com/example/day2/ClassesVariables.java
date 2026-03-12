class learnDataTypes
{
	
	public static void main(String[] args)
	{
		int count=10;
		String name="Siva";
		char initial='N';
		System.out.print("Integer count value is :" + count+"\n");
		String[] contacts = {"Home","Mobile","Office","Emergency1","Emergency2","Emergency3"};
		int[] phNums = {012,123,345,456,567,678};
		
		System.out.print("Total number of contacts is "+ contacts.length +"\n" + "Out of that : \n");
		System.out.print("Contact number for "+contacts[0] +" is "+ phNums[0]+"\n");
		System.out.print("Contact number for "+contacts[4] +" is "+ phNums[4]+"\n");
		
		
	}
}