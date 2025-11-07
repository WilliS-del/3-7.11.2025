package h3;

public class H3_main {
	public static void main(String[] args) {
		int max=5, fix=3, wartend=3;
		boolean istVoll;
		istVoll = max<=wartend+fix;
		if (istVoll==true) {
		wartend= wartend-(max-fix);
		} else fix=fix+wartend;
		if (istVoll==true) {
			fix=max;
		}else wartend=0;
		
		System.out.println(max);
		System.out.println(fix);
		System.out.println(wartend);
		System.out.println(istVoll);
	}
}
