package externalMethods;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;

public class FindCombinations {
    public static ArrayList<String> findCombinations(String[] arr){
        HashSet<String> set = new HashSet<>();
        set.add(Arrays.toString(arr.clone()).replace("[", "").replace("]", "").replaceAll(",", ""));
        for(byte rotation = 0; rotation < arr.length; rotation++){
            String[] rotated = arr.clone();
            for(byte i = 0; i < rotated.length; i++){
                if( i - rotation > -1 ) rotated[i] = arr[i - rotation];
                else rotated[i] = arr[arr.length - rotation + i];
            }
            for(byte first = 0; first < arr.length; first++) {
                for (byte second = (byte) (first + 1); second < arr.length; second++) {
                    String temp = rotated[first];
                    rotated[first] = rotated[second];
                    rotated[second] = temp;
                    set.add(Arrays.toString(rotated).replace("[", "").replace("]", "").replaceAll(",", ""));
                }
            }
        }
        return new ArrayList<>(set);
    }
}
