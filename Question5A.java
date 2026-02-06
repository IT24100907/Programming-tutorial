public class Question5A{
	
	public static int add(int a, int b){
		int addition=(a+b);
		return addition;
	}

    public static int multiply(int m, int n){
        int multiplication=(m*n);
        return multiplication;
    }
	
	public static int square(int k){
		int squared=(k*k);
		return squared;
	}
	
	public static void main(String[] args){
		
		//(3*4+5*7)^2
		int value1=multiply(3, 4);
		int value2=multiply(5, 7);
		int value3=add(value1, value2);
		int result=square(value3);
		
		System.out.println("(3*4 + 5*7)^2 = "+result);
	}
}