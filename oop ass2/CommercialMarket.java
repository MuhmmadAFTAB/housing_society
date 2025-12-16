
public class CommercialMarket {

    private Shop[] shops;

    
    public CommercialMarket(int shopCount) {
        
        this.shops = new Shop[shopCount];

       
        for (int i = 0; i < this.shops.length; i++) {
            String shopId = String.format("S-%02d", i + 1);
            this.shops[i] = new Shop(shopId);
        }
    }

    public int getVacancyCount() {
        int count = 0;
        for (int i = 0; i < this.shops.length; i++) {
            if (this.shops[i].isAvailable()) {
                count++;
            }
        }
        return count;
    }

    
    public Shop[] getAvailableShops() {
       
        int availableCount = this.getVacancyCount();

        
        Shop[] availableShops = new Shop[availableCount];
        
       
        int index = 0;
        for (int i = 0; i < this.shops.length; i++) {
            if (this.shops[i].isAvailable()) {
                availableShops[index] = this.shops[i];
                index++;
            }
        }

       
        return availableShops;
    }

    
    @Override
    public String toString() {
        return String.format("Commercial Market (%d shops, %d vacant)",
                this.shops.length,
                this.getVacancyCount()
        );
    }

   
    public Shop findShopById(String shopid) {
        for (int i = 0; i < this.shops.length; i++) {
            if (this.shops[i].getid().equals(shopid)) {
                return this.shops[i];
            }
        }
        return null; 
    }
}