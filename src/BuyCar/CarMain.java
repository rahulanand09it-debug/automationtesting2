package BuyCar;

public class CarMain {

	public static void main(String[] args) {
		Cars c=new Cars();
		c.mercedes();
		c.BMW();
		c.AUDI();
		CarPrice cp=new CarPrice();
		cp.mercedesprice();
		cp.BMWprice();
		cp.AUDIPrice();
		Features f=new Features();
		f.ADAS();
		f.AirBags();
		f.AllWheelDrive();
		f.HeatedSeats();

	}

}

