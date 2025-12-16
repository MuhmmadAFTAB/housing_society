public class CityHousing{

	private String name;
	HousingSociety society[];
	private int societycount=0;

	static int intialcapacity=3;
	CityHousing(String n){
	this.name=n;
	society=new HousingSociety[intialcapacity];

	}
	
	public String getname(){
	return name;
	}


	public void addsociety(HousingSociety society){
	if(societycount==this.society.length){
	            growarraysize();
	      }

	   this.society[societycount]=society;
		societycount++;
	    }


	


	public void growarraysize(){
		int newcapacity=society.length*2;
		HousingSociety[] newarray=new HousingSociety[newcapacity];
		for(int i=0;i<societycount;i++){
			newarray[i]=this.society[i];
		}
		this.society=newarray;
	}

	public HousingSociety findsociety(String name){
		for(int i=0;i<societycount;i++){
			if(society[i].getname().equals(name)){
				return society[i];
		    }
		 } return null;
		
	}

	public boolean book(String societyname,String name,String id){
	  	for(int i=0;i<societycount;i++){
			if(society[i].getname().equals(societyname)){
				return society[i].book(name,id);}
		    }
		return false;
	}
	public boolean cancel(String societyname,String name,String id){
	  	for(int i=0;i<societycount;i++){
			if(society[i].getname().equals(societyname)){
				return society[i].cancel(name,id);}
		    }
		return false;
	}
	@Override
	public String toString(){
	StringBuilder str=new StringBuilder();
	         str.append(name).append("\n");
		for(int i=0;i<societycount;i++){
			str.append(society[i]).append("\n");
			
		}
		return str.toString();
		
	}
	public HousingSociety[] getsociety(){
	return society;

	}
	public int getsocietycount(){
	return societycount;

	}
	public String getfirstavailablecornerkanalplot(){
		for(int i=0;i<societycount;i++){
			HousingSociety society=this.society[i];
				for(int j=0;j<society.getblockcount();j++){
					Block block=society.getblocks()[j];
					   for (int k = 0; k < block.getplots().length; k++) {
                    
                    
                                                for (int l = 0; l < block.getplots()[k].length; l++) {
                        
                                                           Plot plot = block.getplots()[k][l];
                        
                       
                                                                 if (plot != null &&
                                                                     plot.getavailability() &&
                                                                     plot.gettype() == PlotType.RES_1_KANAL &&
                                                                     plot instanceof CornerPlot) {
                                
                          
                                                                     return "First Available 1-Kanal Corner Plot: " +
                                                                     society.getname() + " > " + 
                                                                     block.getname() + " > " + 
                                                                      plot.toString();
                        }
                    }
                }
            }
        }
		
        return "Sorry, no 1-Kanal Corner Plots are currently available in Lahore.";
    }
}