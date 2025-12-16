public class Block{


private String name;
Plot[][] plots=new Plot[5][];
CommercialMarket market;
Park[] parks;
private int parkCount;

	Block(String name){
	this.name="Block:"+name;
	this.market = new CommercialMarket(15);
	this.parks = new Park[2];
        double[] parkDims = {100.0, 50.0}; 
        this.parks[0] = new Park(this.name + " Main Park", PlotShape.RECTANGLE, parkDims);
        this.parkCount = 1;
	for(int i=0;i<plots.length;i++){
		plots[i]=new Plot[10+i];
		PlotType streetType = getPlotTypeForStreet(i);
                PlotShape streetShape = getShapeForStreet(i);
		for(int j=0;j<plots[i].length;j++){
			double[] plotDims = getDimensionsForShape(streetShape);
			String id=String.format("%d-%03d",i+1,j+1);
			if((j+1)%5==0){
			   double[] parkingDims = {10, 10}; 
                           plots[i][j] = new Plot(id, PlotType.PARKING, PlotShape.RECTANGLE, parkingDims);
		        }else if(i < 3 && (j + 1) % 4 == 0){
				plots[i][j]=new CornerPlot(id,streetType,streetShape,plotDims);
			 }
			else{
			plots[i][j]=new Plot(id,streetType,streetShape,plotDims);
			}
	  }
	}

      }
	public Plot findplot(String id){
		for(int i=0;i<plots.length;i++){
		   for(int j=0;j<plots[i].length;j++){
			if(plots[i][j].getid().equals(id))
				return plots[i][j];
	  }
	}
		return null;
	}

	public boolean book(String id){
		Plot plot=findplot(id);

	if(plot!=null){
		return plot.book();
		
	}
	else{
		return false;
        }
}
	public boolean cancel(String id){
		Plot plot=findplot(id);

	if(plot!=null){
		return plot.cancel();
	}
	else{
		return false;
        }
}
	public Plot[][] getplots() {
        return plots;
    }
    
    public CommercialMarket getmarket() {
        return market;
    }

	public String getname() {
        return name;
    }
	private PlotType getPlotTypeForStreet(int streetIndex) {
        switch (streetIndex) {
            case 0: return PlotType.RES_5_MARLA;
            case 1: return PlotType.RES_10_MARLA;
            case 2: return PlotType.RES_1_KANAL;
            case 3: return PlotType.COMM_SHOP; 
            case 4: return PlotType.COMM_OFFICE;
            default: return PlotType.PARKING; 
        }
    }

	private double[] getDimensionsForShape(PlotShape shape) {
        if (shape == PlotShape.TRAPEZOID) {
            
            return new double[]{50.0, 60.0, 30.0}; 
        }
        
        return new double[]{30.0, 50.0}; 
    }

	private PlotShape getShapeForStreet(int streetIndex) {
        
        if (streetIndex == 2) { 
            return PlotShape.TRAPEZOID;
        }
        
        return PlotShape.RECTANGLE; 
    }

	public void displaylayout(){
	System.out.println(name);
	for(int i=0;i<plots.length;i++){
		System.out.println("Street:"+(i+1));
		for(int j=0;j<plots[i].length;j++){
			System.out.println(plots[i][j]);
	    }
		System.out.println("\n");
	  }
		System.out.println(market);
		System.out.println(parks[0]);
 	}
	@Override
    public String toString() {
        
        StringBuilder sb = new StringBuilder();
        sb.append("--- ").append(this.name).append(" ---\n");
        sb.append("Plot Layout (A=Available, X=Booked):\n");

        
        for (int i = 0; i < this.plots.length; i++) {
            sb.append("Street ").append(i + 1).append(": ");
            for (int j = 0; j < this.plots[i].length; j++) {
                char status = this.plots[i][j].getavailability() ? 'A' : 'X';
                sb.append("[").append(status).append("] ");
            }
            sb.append("\n"); 
        }

       
        sb.append("\nAmenities:\n");
        
        for (int i = 0; i < this.parkCount; i++) {
            sb.append("  - ").append(this.parks[i].toString()).append("\n");
        }
        sb.append("  - ").append(this.market.toString()).append("\n");
        sb.append("---------------------\n");
        
        return sb.toString();
    }
}