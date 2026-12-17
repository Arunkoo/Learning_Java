public class Lasagna {
    //cookingTime and layerTime should not be hardcoded as they can change in future but all instance of lasagna share them...
    private int cookingTime = 40;
    private int layerTime = 2;
   
    public int expectedMinutesInOven(){
        return cookingTime;
    }
    
    public int remainingMinutesInOven(int OvenTime) {
        return cookingTime - OvenTime;
    }
    
    public int preparationTimeInMinutes(int layerAdded) {
        return layerAdded * layerTime;
    }
   
    public int totalTimeInMinutes(int layerAdded, int OvenTime) {
        return preparationTimeInMinutes(layerAdded) + OvenTime;
    }
}
