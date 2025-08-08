

 class Main
       {
	public static void main(String[] args)
               {
		AndhraBank obj = new AndhraBank();
		obj.AndhraBankBook();
		obj.balanceEnqury();
		obj.bankBook();
		obj.withDraw();

	      }

}

interface Rbi 
          {
	/// rbi rules
	public void bankBook();

	public void balanceEnqury();

	public void withDraw();

}

class AndhraBank implements Rbi 
         {

	@Override
	public void bankBook()
        {
		System.out.println("AndhraBank BankBook is Created ");
	}

	@Override
	public void balanceEnqury()
        {
		System.out.println("AndhraBank balanceEnqury successfull ");
	}

	@Override
	public void withDraw() 
        {
		System.out.println("AndhraBank Amount is withDraw successfull");

	}

	public void AndhraBankBook()
        {
		System.out.println("AndhraBankBook is created");
	}

}

class StateBankofIndia implements Rbi
        {

	@Override
	public void bankBook() {
		System.out.println("StateBankofIndia BankBook is Created ");
	}

	@Override
	public void balanceEnqury() {
		System.out.println("StateBankofIndia balanceEnqury successfull ");

	}

	@Override
	public void withDraw() {
		System.out.println("StateBankofIndia Amount is withDraw successfull");
	}

	public void StateBankofIndiaBook() {
		System.out.println("StateBankofIndia is created");

	}
}

class IndianBank implements Rbi 
          {

	@Override
	public void bankBook() {
		System.out.println("IndianBank BankBook is Created ");
	}

	@Override
	public void balanceEnqury() {
		System.out.println("IndianBank balanceEnqury successfull ");

	}

	@Override
	public void withDraw() {
		System.out.println("IndianBank Amount is withDraw successfull");

	}

	public void IndianBankBook() {
		System.out.println("IndianBank is created");

	}
}