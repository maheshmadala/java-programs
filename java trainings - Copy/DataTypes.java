class  Account {  
                                       int i = 20 ;
                                       byte ess = 110;
                                       short s = 140;
                                       long L = 7000L;
                                       float f = 8.5f;
                                      double d = 18.05;
                                      char c = 'M';
                                      boolean b = false;
                                 void displayvalues(){
       System.out.println("BYTE value: "+ e);
      System.out.println("SHORT : "+ s);
     System.out.println("LONG :"+ L);
     System.out.println( "FLOAT :"+ f);
    System.out.println("DOUBLE :"+ d);
     System.out.println("CHAR :"+ c);
    System.out.println("BOOLEAN :"+ b);
    System.out.println("INT :"+ i);
    }
    public static void main (String[] args ) {
                  Account ac =new Account();
              ac.displayvalues();
        }
}
           
             