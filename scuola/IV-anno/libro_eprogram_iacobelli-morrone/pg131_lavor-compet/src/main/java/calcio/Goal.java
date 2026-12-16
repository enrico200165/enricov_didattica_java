package calcio;

public class Goal 
{
     private int minuto;
     private boolean autogoal;
     private Calciatore marcatore;

     public Goal(int minuto, boolean autogoal, Calciatore marcatore)
     {
          this.minuto=minuto;
          this.autogoal=autogoal;
          this.marcatore=marcatore;
     }
	
     public Calciatore getMarcatore()
     { 
         return marcatore; 
     }
	
     public int getMinuto()
     { 
         return minuto; 
     }
	
     public boolean autogoal()
     { 
         return autogoal; 
     }

     public String toString()
     {
          return "[Goal]: minuto" + " " + minuto + " autogoal" + 
                 " marcatore" + " " + marcatore;
     }
}
