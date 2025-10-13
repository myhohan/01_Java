package toy.factory.run;
import toy.factory.service.ToyFactory;
public class ToyRun {
	public static void main(String[] args) {
		
		
		ToyFactory service = new ToyFactory();
		
		service.menu();
	}
}
