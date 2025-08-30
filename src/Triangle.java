
public class Triangle implements Shape{
	
	private final double base;
	private final double height;
	
	public Triangle(double base, double height) {
		this.base = base;
		this.height = height;
	}
	
	@Override
	public double getArea() {
		return this.base*this.height/2;
	}

	public double getBase() {
		return base;
	}
	public double getHeight() {
		return height;
	}
}
