import java.util.*;
class Volume_Of_Cylinder{
    public static void main(String[] args){
	    Scanner sc = new Scanner(System.in);
		int radius = sc.nextInt();
		int height = sc.nextInt();
		int Volume = π * radius^2 * height;
		System.out.println(Volume);
	}
}