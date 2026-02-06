public class Question5B{
	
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
		
		//(4+7)^2 + (8+3)^2
		int value1=add(4, 7);
		int value2=add(8, 3);
		int value3=square(value1);
		int value4=square(value2);
		int result=add(value3, value4);
		
		System.out.println("(4+7)^2 + (8+3)^2 = "+result);
	}
}