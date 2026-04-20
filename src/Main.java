import java.util.ArrayList;
import java.util.HashMap;

public class Main {
    public static void main(String[] args) {


        HashMap<String, ArrayList<SWSystem>> allSystems = SWSystemData.getAllSystems();


        ArrayList<SWSystem> webSystems = allSystems.get("Web");


        SWSystem shopSphere = null;
        for (SWSystem s : webSystems) {
            if (s.getName().equals("ShopSphere")) {
                shopSphere = s;
            }
        }


        ArrayList<QualityDimension> dimensions = shopSphere.getDimensions();


        dimensions.get(0).getCriteria().get(0).setMeasuredValue(94);
        dimensions.get(0).getCriteria().get(1).setMeasuredValue(91);


        dimensions.get(1).getCriteria().get(0).setMeasuredValue(99.2);
        dimensions.get(1).getCriteria().get(1).setMeasuredValue(2.1);


        dimensions.get(2).getCriteria().get(0).setMeasuredValue(220);
        dimensions.get(2).getCriteria().get(1).setMeasuredValue(38);


        dimensions.get(3).getCriteria().get(0).setMeasuredValue(72);
        dimensions.get(3).getCriteria().get(1).setMeasuredValue(8.5);


        shopSphere.printReport();
    }
}