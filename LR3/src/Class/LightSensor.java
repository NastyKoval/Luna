package Class;
import Interface.Sensor;
import Record.LightIntensity;

public class LightSensor implements Sensor {
    private LightIntensity intensityData;
    public LightSensor(LightIntensity intensityData){
        this.intensityData = intensityData;
    }// хранит данные об освещенности
    @Override
    public String getType(){ // тип сенсора именно название
        return "light";
    } //тип сенсора
    @Override
    public Object readData() {
        return intensityData;// данные которые он передает
    }
}
