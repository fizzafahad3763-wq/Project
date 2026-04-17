/*
This Page was coded by Lacie Carey.
 */
package isa;


import java.util.Arrays;




public class DVD extends Item {
    private String director;
    private String[] audioLanguages;
    
    public DVD (String title, String director, Member donatedBy, String language, String[] audioLanguages){
        super(title, language, donatedBy);
        this.director = director;

        

        this.audioLanguages = new String[audioLanguages.length];
        for (int i = 0; i < audioLanguages.length; i++) {
            this.audioLanguages[i] = audioLanguages[i];
}


    }
    
    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    
    public String[] getAudioLanguages(){
        return audioLanguages;
    }
    
    public void setAudioLanguages(String[] languages){
        this.audioLanguages = new String[languages.length];
        for(int i = 0; i< languages.length; i++)
        {
            
        
        this.audioLanguages[i] = languages[i];
        }
    }
    
   
    
    @Override
    public String toString(){
        return "DVD(Title: " + getTitle() +", Director: " + director + 
                ", Language: " + getLanguage() + 
                ", Audio Languages: " + Arrays.toString(audioLanguages) + ")";


    }
}