
public class Park {

    private String name;
    private PlotShape shape;    
    private double[] dimensions;

    
    public Park(String name, PlotShape shape, double[] dimensions) {
        this.name = name;
        this.shape = shape;
        this.dimensions = dimensions; 
    }

    
    public double getArea() {
        switch (this.shape) {
            case RECTANGLE: 
                
                if (this.dimensions.length >= 2) {
                    
                    return this.dimensions[0] * this.dimensions[1];
                }
                break; 

            case TRAPEZOID:
                
                if (this.dimensions.length >= 3) {
                    
                    return ((this.dimensions[0] + this.dimensions[1]) / 2.0) * this.dimensions[2];
                }
                break;

            case L_SHAPE:
                
                if (this.dimensions.length >= 4) {
                    return (this.dimensions[0] * this.dimensions[1]) + (this.dimensions[2] * this.dimensions[3]);
                }
                break;
        }
        
        return 0.0;
    }

    public String getName() { 
        return name;
    }

    public PlotShape getShape() { 
        return shape;
    }

   
    @Override 
    public String toString() {
        
        return String.format("Park '%s' (%s, Area: %.1f su)",
                this.name,
                this.shape,
                this.getArea() 
        );
    }

} 