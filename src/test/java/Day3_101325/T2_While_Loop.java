package Day3_101325;

public class T2_While_Loop {
    public static void main(String[] args) {

      //Create a linear array of countries
      String[]  countries = new String[]{"USA" ,"Canada","Mexico","Bangladesh","China","India"};

      //Loop through entire linear array and print out each of the value using while
        int i = 0; //your starting point comes first
        while(i < countries.length){
            System.out.println("Country is " + countries[i]);

            i++; // Which is same as i = 1 +1;
        }//end of loop
    }//end of main
}//end of class