public class Lasagna {
    //cookingTime and layerTime should not be hardcoded as they can change in future but all instance of lasagna share them...
    private int cookingTime = 40;
    private int layerTime = 2;
    // TODO: define the 'expectedMinutesInOven()' method
    public int expectedMinutesInOven(){
        return cookingTime;
    }
    // TODO: define the 'remainingMinutesInOven()' method
    public int remainingMinutesInOven(int OvenTime) {
        return cookingTime - OvenTime;
    }
    // TODO: define the 'preparationTimeInMinutes()' method
    public int preparationTimeInMinutes(int layerAdded) {
        return layerAdded * layerTime;
    }
    // TODO: define the 'totalTimeInMinutes()' method
    public int totalTimeInMinutes(int layerAdded, int OvenTime) {
        return preparationTimeInMinutes(layerAdded) + OvenTime;
    }
}
