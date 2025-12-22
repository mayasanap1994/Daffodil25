package com.variableblockmethod;

public class VariableConcept {
	int x = 10;  
	int y=24;
	static int m = 55;
	static int n = 11;
	
	public void add() {
		int p =99;
		int q = 11;
		int mul = p+q;
		System.out.println(mul );
		int result = x+y;
		System.out.println(result);
		
	}
	public static void ans() {
		int ans = m-n;
		
		System.out.println(ans);
	}

	public static void main(String[] args) {
		VariableConcept v = new VariableConcept();
		v.add();
		ans();
		
	}

}
