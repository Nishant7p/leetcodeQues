class Cashier {
    public HashMap<Integer,Integer> set;
    public int discount;
    public int n;
    public int c;


    public Cashier(int n, int discount, int[] products, int[] prices) {
        set=new HashMap();
        this.discount=discount;
        c=1;

        for(int i=0;i<products.length;i++){
            set.put(products[i],prices[i]);
        }
        this.n=n;



        
    }
    
    public double getBill(int[] product, int[] amount) {
        double total=0;
        int ch=0;
        if(c==n){
            ch=1;
            c=1;



        }
        else{
            c++;
        }
        for(int i=0;i<product.length;i++){
            total=total+amount[i]*set.get(product[i]);
        }
        if(ch==1){
            //System.out.println(total);
             //System.out.println("bef");
            total=total*((100-discount)/100.0);
             //System.out.println(total);
        }
        return total;
        
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */