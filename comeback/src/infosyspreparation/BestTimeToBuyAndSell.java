package infosyspreparation;

public class BestTimeToBuyAndSell {

	public static void main(String[] args) {
		int[] array = {5, 1, 8, 2, 10, 1, 12};
		int maxProfit = 0;
		int buyDay = array[0];
		
		
		for(int i = 0; i<array.length;i++) {
			int currentProfit = array[i]-buyDay;
			if(currentProfit>maxProfit) {
				maxProfit = currentProfit;
			}
			if(buyDay>array[i]) {
				buyDay=array[i];
			}
		}
		System.out.println(maxProfit);

	}

}
