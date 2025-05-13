package April21;

public class Program {

	void ArithematicOper(int a,int b) {
		System.out.println(a+b);
		System.out.println(a-b);
		System.out.println(a*b);
		int c=a/b;
		System.out.println(c);



	}

	void relationalOper(int x,int y) {

		System.out.println(x<y);
		System.out.println(x>y);
		System.out.println(x==y);
		System.out.println(x<=y);
		System.out.println(x>=y);
		System.out.println(x!=y);

	}

	void  LogicalOper( int x,int y) {

		System.out.println(x>y && y>x);
		System.out.println(x<y || y<x);
		System.out.println(x<y && x>y);
		System.out.println(x<y || x>y);
		Program.uniryOper();


	}

	public static void  uniryOper() {
		

	    int value=10;
		System.out.println(value);
		value++;
		System.out.println(value);
		++value;
		System.out.println(value);


	}
	/*
	  public class AndVsDoubleAnd {
    
    public static boolean checkA() {
        System.out.println("checkA() is called");
        return false;
    }

    public static boolean checkB() {
        System.out.println("checkB() is called");
        return true;
    }

    public static void main(String[] args) {
        System.out.println("Using & operator:");
        if (checkA() & checkB()) {
            System.out.println("Both are true");
        } else {
            System.out.println("At least one is false");
        }

        System.out.println("\nUsing && operator:");
        if (checkA() && checkB()) {
            System.out.println("Both are true");
        } else {
            System.out.println("At least one is false");
        }
    }
}
*/

}
