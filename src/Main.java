import java.rmi.UnexpectedException;
import java.util.*;

public class Main {
    public static void main(String[] args){

        Scanner scan = new Scanner(System.in);

        ArrayList<String> history = new ArrayList<>();

        Map<String, String> map = new HashMap<>();

        byte[] counter = {-1};

        List.of(new String[][]{
                {"+", "add", "plus", "sum"}, {"-", "minus", "sub", "subtract"}, {"*", "mult", "multiply"},
                {"/", "\\", "divide", "division"},{"**", "^^", "exp", "exponent", "power", "pow"},{"log", "logarithm"},
                {"root"},{"%", "remain", "remainder", "mod", "modular"}, {"//", "quotient", "result"},
                {"|", "or", "bit or", "bitwise or", "or bit", "or bitwise"},
                {"&", "and", "bit and", "bitwise and", "and bit", "and bitwise"},{"^", "xor", "bit xor", "bitwise xor", "xor bit"},
        }).forEach(list -> {counter[0]++; for(String e : list) map.put(e, new String[]
                {"+", "-", "*", "/", "**", "log", "root", "%", "//", "|", "&", "^"}[counter[0]]);
        } );

        counter[0] = -1;

        List.of(new String[][][]{
                {       {"<<"},
                        {"left", "shift"}, {"left", "signed", "shift"},
                        {"left", "shift", "bit"}, {"left", "shift", "bit", "signed"},
                        {"left", "shift", "bitwise"}, {"left", "shift", "bitwise", "signed"}
                },{     {">>"},
                        {"right", "shift"}, {"right", "signed", "shift"},
                        {"right", "shift", "bit"}, {"right", "shift", "bit", "signed"},
                        {"right", "shift", "bitwise"}, {"right", "shift", "bitwise", "signed"}
                },{     {">>>"},
                        {"right", "shift", "unsigned"}, {"right", "shift", "bit", "unsigned"},
                        {"right", "shift", "bitwise", "signed"}
                }
        }).forEach(array -> {counter[0]++; for(String[] list : array) findCombinations(list)
                .forEach(e -> map.put(e, new String[]{"<<", ">>", ">>>"}[counter[0]]));});

        While: while(true){

            print("select option: \n1 - Show history \n2 - Calculate \n3 - exit");

            String option = scan.next().toLowerCase();
            switch (option){

                case("show history"):
                case("1"):
                    if( history.isEmpty() )  print("empty history...");
                    else for (String item : history)  print(item);
                    print("");
                    break;

                case("calculate"):
                case("2"):
                    print("write 2 numbers");

                    double firstNum;
                    try{
                        firstNum = scan.nextDouble();
                    }
                    catch(InputMismatchException e){
                        try{
                            firstNum = stringToNumber( String.valueOf( scan.nextLine() ) );
                        }
                        catch(UnexpectedException u){
                            print(u.getMessage() + "\nset default value of 2 \nenter next number");
                            firstNum = 2.0;
                        }
                    }

                    double secondNum;
                    try{
                        secondNum = scan.nextDouble();
                    }
                    catch(InputMismatchException e){
                        try{
                            secondNum = stringToNumber( String.valueOf( scan.nextLine() ) );
                        }
                        catch(UnexpectedException u){
                            print(u.getMessage() + "\nset default value of 2 \n");
                            secondNum = 2.0;
                        }
                    }

                    print("""
                        enter default operator:
                            +    | add       | plus         | sum
                            -    | minus     | sub          | subtract
                            *    | mult      | multiply
                            /    | \\         | divide       | division
                            **   | ^^        | exp          | exponent    | power  | pow
                            %    | remain    | remainder    | mod         | modular
                            //   | quotient  | result
                            log  | logarithm -  second number will be used as log's base
                            root             -  second number will be used as root's base
                        
                        or bitwise operators (only for integers, decimal will be converted to integer) :
                            '|'  | or        | bit or       | bitwise or  | or bit   ... etc.
                            &    | and       | bit and      | bitwise and | and bit  ... etc.
                            ^    | xor       | bit xor      | bitwise xor | xor bit  ... etc.
                            <<   | <         | shift left   | signed left bit shift  ... etc.
                            >>   | >         | shift right  | signed right bit shift ... etc.
                            >>>  | bit unsigned right shift |  unsigned right shift  ... etc.
                        """);
                    String operator = scan.nextLine();

                    print("enter boolean value to determine whether you need to save this calculation");
                    boolean needToSaveToHistory;
                    try{
                        needToSaveToHistory = scan.nextBoolean();
                    }
                    catch(InputMismatchException e){
                        print("unexpected input: " + e.getCause() + ", set default value of true\n");
                        needToSaveToHistory = true;
                        scan.next();
                    }

                    print("num1: " + firstNum + "\nnum2: " + secondNum + "\noperator: " + operator + "\nsaved to history: " + needToSaveToHistory);

                    if( map.containsKey(operator) ) {
                        double res = switch (map.get(operator)) {
                            case ("+")    -> firstNum + secondNum;
                            case ("-")    -> firstNum - secondNum;
                            case ("*")    -> firstNum * secondNum;
                            case ("/")    -> firstNum / secondNum;
                            case ("**")   ->     Math.pow   (firstNum, secondNum);
                            case ("log")  ->     Math.log (firstNum) / Math.log(secondNum);
                            case ("root") ->     Math.pow   (firstNum, 1.0f / secondNum);
                            case ("%")    -> firstNum % secondNum;
                            case ("//")   ->     Math.floor (firstNum / secondNum);
                            case ("|")    -> (long) firstNum  |  (long) secondNum;
                            case ("&")    -> (long) firstNum  &  (long) secondNum;
                            case ("^")    -> (long) firstNum  ^  (long) secondNum;
                            case ("<<")   -> (long) firstNum  << (long) secondNum;
                            case (">>")   -> (long) firstNum  >> (long) secondNum;
                            case (">>>")  -> (long) firstNum >>> (long) secondNum;
                            default -> {
                                print("unused:");
                                yield 0.0;
                            }
                        };
                        if (needToSaveToHistory) history.add(firstNum + " and " + secondNum + " , used operator : " + operator + " , with result : " +  res);
                        print("result: " + res + "\n");
                    }
                    else {
                        print("unknown operator: " + operator + "\n");
                    }
                    break;

                case("exit"):
                case("3"):
                    break While;

                default:
                    print("unknown option: " + option + "\n");
                    break;
            }
        }
    }
    public static void print(String str) { System.out.println(str); }
    public static double stringToNumber(String s) throws UnexpectedException{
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