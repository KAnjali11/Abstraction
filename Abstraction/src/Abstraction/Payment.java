package Abstraction;

abstract class Payment {
	abstract void makePayment(double amount) ;
	void paymentSuccess() {
		System.out.println("payment completed successfully");
	}

}
