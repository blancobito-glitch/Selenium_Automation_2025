package actionitems;

import java.util.ArrayList;

public class Assignment_2 {
    public static void main(String[] args) {

        ArrayList<String> region = new ArrayList<>();
        region.add("Puerto Rico");
        region.add("Dominican Republic");
        region.add("Cuba");

        ArrayList<Integer> areaCode = new ArrayList<>();
        areaCode.add(939);
        areaCode.add(829);
        areaCode.add(535);

        System.out.println("First region " + region.get(0) + " Last region " + region.get(2));

        System.out.println("Second area code " + areaCode.get(1) + " Third area code " + areaCode.get(2));

        System.out.println("Size of region list " + region.size());

    }//end of main
}//end of class