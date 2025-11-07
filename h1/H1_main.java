package h1;

public class H1_main {
	public static void main(String[] args) {
		double guthaben=1, monEingang=2;
		boolean warnhinweis, negativ;
		int rating=3;
		warnhinweis = monEingang<0;
		negativ = guthaben<0;
		if (guthaben > 0) {
			guthaben= guthaben+3;
		}
		if (guthaben == 0) {
				guthaben= guthaben+2;
	}
		if (guthaben < 0) {
			if (guthaben*guthaben <= monEingang*monEingang) {
				rating+=1;
				warnhinweis = rating<0;
			}
			
}
		System.out.println(guthaben);
		System.out.println(monEingang);
		System.out.println(warnhinweis);
		System.out.println(negativ);
		System.out.println(rating);
}
}