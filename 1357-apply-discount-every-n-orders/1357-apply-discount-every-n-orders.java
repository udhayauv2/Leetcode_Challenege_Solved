class Cashier {
    int cusno;
    int n;
    int discount;
    int[] products;
    int[] prices;
    Map<Integer, Integer> map;
    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.products = products;
        this.prices = prices;
        this.map = new HashMap<>();
        this.cusno = 1;
        for(int i=0;i<products.length;i++){
            map.put(products[i] , prices[i]);
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        double bill = 0;
        for(int i=0;i<product.length;i++){
            bill += (map.get(product[i])*amount[i]);
        }
        if(cusno%n == 0) bill = bill * ((100-discount)/100.0);
        cusno++;
        return bill;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */