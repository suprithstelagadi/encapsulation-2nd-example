package encap;

public class Bank {
    private long AN;
    private int CVV;
    private String Expig;
    public String AH ;


    public void setAN(long AN){
        this.AN = AN;
    }

    
    public void setCVV(int CVV){
        this.CVV = CVV;
    }

    
    public void setExpig(String Expig){
        this.Expig = Expig;
    }

    public long getAN(){
        return  AN;
    } 


    public int getCVV(){
        return CVV;
    }

    public String getExpig(){
        return  Expig;
    }

}
