package trocit2;



import Models.Club;
import Models.Communaute;
import Models.Rating;


public interface MyListener {
  
    public void onClickListener(Communaute communaute);

    public void onClickListener(Club club);
     public void onClickListener(Rating rate);
    
}
