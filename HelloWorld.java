public final class HelloWorld {

	private static final String AUTHOR = "Antonio Scharmuller";

	public static void main(final String[] args) {

		System.out.println("This program is running in a PC with " + Runtime.getRuntime().availableProcessors() + " logic processors!");
		System.out.println("This program has been realised by " + AUTHOR);
	}
}
