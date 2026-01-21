public class EstimatePI{
   public static void main (String [] args){
       Fraction MILU = new Fraction(355, 113);
        double EPSLILON = Math.abs(Math.PI - MILU.toDecimal()); 
       while(Math.abs(Math.PI-MILU.toDecimal())>=EPSLILON){
           if(MILU.toDecimal()<Math.PI){
               MILU.setNum(MILU.getNum()+1);
           }else{
               MILU.setDenom(MILU.getDenom()+1);
           }
       }
       System.out.println(MILU);
   }
}