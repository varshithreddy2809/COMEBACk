package infosyspreparation;

public class MaximumSubArray {

	public static void main(String[] args) {
		 int [] array = {-2,1,-3,4,-1,2,1,-5,4};
		 int maxSum = array[0];
		 int currentSum = 0;
		 for(int i = 1;i<array.length;i++) {
			 
			 currentSum = currentSum+array[i];
			 if(currentSum<0) {
				 currentSum = 0;
			 }
			 if(currentSum>maxSum) {
				 maxSum=currentSum;
			 }
			 
		 }
		 System.out.println(maxSum);
	}

}
