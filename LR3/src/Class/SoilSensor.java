package Class;
import Interface.Sensor;
import Record.LightIntensity;
import Enum.Material;
import Interface.Sensor;

public class SoilSensor implements Sensor {
    private Material soilType;
    public SoilSensor(Material soilType){
        this.soilType = soilType;
    }
    @Override
    public String getType(){
        return "soil";
    }
    @Override
    public Object readData(){
        return soilType;
    }
}
