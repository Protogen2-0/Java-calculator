package externalMethods;

import java.rmi.UnexpectedException;
import java.util.HashMap;

public class StringToNumber {
    public static double stringToNumber(String s) throws UnexpectedException {
        if(s.equalsIgnoreCase("zero")) return 0.0;

        double result = s.startsWith("-") || s.startsWith("minus") ? -0.0 : 0.0;

        s = s.replaceAll("-", " ").replace("minus", "");

        while(s.contains("  ")) s = s.replaceAll(" {2}", " ");
        if(s.startsWith(" ")) s = s.replaceFirst(" ", "");
        if(s.endsWith(" ")) s = s.substring(0, s.length() - 1);

        long intermediateResult = 0;

        HashMap<String, Byte> smallMap = new HashMap<>(){{
            put("one"      , (byte)  1);put("two"      , (byte)  2);put("three"    , (byte)  3);
            put("four"     , (byte)  4);put("five"     , (byte)  5);put("six"      , (byte)  6);
            put("seven"    , (byte)  7);put("eight"    , (byte)  8);put("nine"     , (byte)  9);
            put("ten"      , (byte) 10);put("eleven"   , (byte) 11);put("twelve"   , (byte) 12);
            put("thirteen" , (byte) 13);put("fourteen" , (byte) 14);put("fifteen"  , (byte) 15);
            put("sixteen"  , (byte) 16);put("seventeen", (byte) 17);put("eighteen" , (byte) 18);
            put("nineteen" , (byte) 19);put("twenty"   , (byte) 20);put("thirty"   , (byte) 30);
            put("forty"    , (byte) 40);put("fifty"    , (byte) 50);put("sixty"    , (byte) 60);
            put("seventy"  , (byte) 70);put("eighty"   , (byte) 80);put("ninety"   , (byte) 90);
        }};

        HashMap<String, Long> bigMap = new HashMap<>(){{
            put("hundred" ,      100L     );put("thousand",      1000L    );put("million" ,    1000000L   );
            put("billion" ,   1000000000L );put("trillion", 1000000000000L);
        }};

        byte i = -1;

        for(String word : s.split(" ")){
            i++;
            if( smallMap.containsKey(word) ){
                intermediateResult += smallMap.get(word);
            } else if( bigMap.containsKey(word) ){
                if(bigMap.get(word) == 100L) intermediateResult = intermediateResult > 0 ? intermediateResult * 100L : 100L;
                else intermediateResult = intermediateResult > 0 ? intermediateResult * bigMap.get(word) : bigMap.get(word);
                result += intermediateResult;
                intermediateResult = 0;
            } else if(word.equalsIgnoreCase("point")){
                double rest = stringToNumber( s.substring(s.lastIndexOf("point") + 5) );
                result += intermediateResult;
                return Double.parseDouble( (long) result + "." + (long) rest);
            }
            else{
                throw new UnexpectedException("""
                                               unknow token: %s, At index: %s
                                               With result: %s
                                               And intermediate result: %s
                                               Initial string: %s
                                              """.formatted(word, i, result, intermediateResult, s)
                );
            }
        }
        return result + intermediateResult;
    }
}
