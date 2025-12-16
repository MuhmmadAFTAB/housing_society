public class CornerPlot extends Plot{

	CornerPlot(String id,PlotType type,PlotShape shape,double[] dimensions){

		super(id,type,shape,dimensions);


	}
@Override
public double getprice(){

return (super.getprice())*1.08;

}

@Override 
public String toString(){

return String.format("ID:%s [Type:%s|Shape:%s|Price:%f|Availabilty:%s]",this.getid(),this.gettype(),this.getshape(),getprice(),this.getavailability()? "Yes" : "No");

}











}