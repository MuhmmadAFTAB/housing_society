public class HousingSociety{

	private String name;
	Block block[];
	private int blockcount=0;

	static int intialcapacity=3;
	HousingSociety(String n){
	this.name=n;
	block=new Block[intialcapacity];

	}
	



	public void addblock(Block block){
	if(blockcount==this.block.length){
	            growarraysize();
	      }

	   this.block[blockcount]=block;
		blockcount++;
	    }


	


	public void growarraysize(){
		int newcapacity=block.length*2;
		Block[] newarray=new Block[newcapacity];
		for(int i=0;i<blockcount;i++){
			newarray[i]=this.block[i];
		}
		this.block=newarray;
	}

	public Block findblock(String name){
		for(int i=0;i<blockcount;i++){
			if(block[i].getname().equals(name)){
				return block[i];
		    }
		 } return null;
		
	}

	public boolean book(String name,String id){
	  	for(int i=0;i<blockcount;i++){
			if(block[i].getname().equals(name)){
				return block[i].book(id);}
		    }
		return false;
	}
	public boolean cancel(String name,String id){
	  	for(int i=0;i<blockcount;i++){
			if(block[i].getname().equals(name)){
				return block[i].cancel(id);}
		    }
		return false;
	}
	@Override
	public String toString(){
	StringBuilder str=new StringBuilder();
	         str.append(name).append("\n");
		for(int i=0;i<blockcount;i++){
			str.append(block[i]).append("\n");
			
		}
		return str.toString();
		
	}
	public Block[] getblocks(){
	return block;

	}
	public int getblockcount(){
	return blockcount;

	}
	public String getname(){
	return name;

	}

}