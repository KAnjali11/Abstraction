package Abstraction;

public class AbtractionExample {

	public static void main(String[] args) {
		Payment payment=new crditCardPayment();
		payment.makePayment(2000.00);
		payment.paymentSuccess();
		
		payment = new UPIPayment();
        payment.makePayment(500);
        payment.paymentSuccess();
	}

}
