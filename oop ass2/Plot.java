public class Plot{

 private String id;
 private PlotType type;
 private PlotShape shape;
 private boolean isAvailable=true;
 double[] dimensions;
	Plot(String id,PlotType type,PlotShape shape,double[] dimensions){

		this.id=id;
		this.type=type;
		this.shape=shape;
		this.dimensions=dimensions;


	}

	


	public String getid(){
		return id;
	}


	public PlotType gettype(){
		return type;
	}


	public PlotShape getshape(){
		return shape;
	}
	public double getprice(){
		return this.type.getPrice();
	}
	public boolean getavailability(){
		return isAvailable;
	}
	
	public boolean book(){
		if(isAvailable){
			isAvailable=false;
			return true;
		}
		else{
			return false;
			
		}
	}
	public boolean cancel(){
		if(!isAvailable){
			isAvailable=true;
			return true;
		}
		else{
			return false;
			
		}
	}


	@Override
	public String toString(){
		return String.format("ID:%s [Type:%s|Shape:%s|Price:%f|Availabilty:%s]",id,type,shape,getprice(),isAvailable? "Yes":"No");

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
                    // FIX: Corrected Trapezoid formula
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


}