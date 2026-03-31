import java.io.IOException;
import java.rmi.UnexpectedException;
import java.util.*;
import java.nio.file.Files;
import java.nio.file.Path;

import static externalMethods.Print.*;
import static externalMethods.StringToNumber.*;
import static externalMethods.FindCombinations.*;
import static fileSystem.history.AddingToHistory.*;
import static fileSystem.history.ReplacingHistory.*;
import static fileSystem.history.SaveDeletingHistory.*;
import static fileSystem.history.ImportHistoryFromFile.*;
import static fileSystem.history.MakeSureThisFileExists.*;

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
                {"&", "and", "bit and", "bitwise and", "and bit", "and bitwise"},{"^", "xor", "bit xor", "bitwise xor", "xor bit", "xor bitwise"},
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

        Path path = Path.of("history/history.txt");
        makeSureThisFileExists(path);
        try{
            List<String> listOfStrings = Files.readAllLines(path);
            if(!listOfStrings.isEmpty()){
                print("you have history.txt, do you want to include its content ?\ncontent: ");
                if(listOfStrings.size() < 5) {
                    print("[");
                    listOfStrings.forEach(string -> print(string));
                    print("]");
                }
                else{
                    print("[ " + listOfStrings.get(0) + " \n" + listOfStrings.get(1) + " \n...\n"
                            + listOfStrings.get(listOfStrings.size() - 2) + " \n" + listOfStrings.get(listOfStrings.size() - 1) + " ]");
                }
                print("1 - yes \n2 - no");
                String answer = scan.nextLine().toLowerCase();
                if(answer.equals("1") || answer.equals("yes")){
                    print("importing history...");
                    history = importHistoryFromFile(path);
                    print("history imported successfully");
                }
                else print("history wasn't imported");
            }
        } catch (IOException i) {
            print("can't read file, IO exception: " + i);
        }

        While: while(true){

            print("select option: \n1 - Show history \n2 - Calculate \n3 - exit");

            String option = scan.nextLine().toLowerCase();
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
                        firstNum = Double.parseDouble(scan.nextLine());
                    }
                    catch(NumberFormatException e){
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
                        secondNum = Double.parseDouble(scan.nextLine());
                    }
                    catch(NumberFormatException e){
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

                    print("enter boolean value to determine whether you need to save this calculation \n1 - true \n2 - false");
                    boolean needToSaveToHistory = false;
                    String bool = scan.nextLine().toLowerCase();
                    if(bool.equals("1") || bool.equalsIgnoreCase("true")) {
                        needToSaveToHistory = true;
                    } else if(!bool.equals("2") && !bool.equalsIgnoreCase("false")) {
                        print("unknown value: " + bool + " , setting to default 'false' ");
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
                                print("IDE is so angry w/o default branch, unused:");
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
                    print("before exiting do you need to change history file?\n1 - yes \n2 - no");
                    String wantToChange = scan.nextLine().toLowerCase();
                    if(wantToChange.equals("1") || wantToChange.equals("yes")){
                        print("""
                                select saving option:
                                0 - never mind i don't want to change anything...
                                1 - save history with local history
                                2 - save ONLY local history
                                3 - delete EVERYTHING
                                """);
                        String answer = scan.nextLine().toLowerCase();
                        switch (answer){
                            case("1"):
                                print("saving...");
                                addingToHistory(path, history);
                                print("history saved");
                                break;
                            case("2"):
                                print("deleting old history...");
                                saveDeletingHistory(path);
                                print("deleted old history, saving new...");
                                replacingHistory(path, history);
                                print("saved history");
                                break;
                            case("3"):
                                print("deleting everything...");
                                saveDeletingHistory(path);
                                break;
                            default:
                                print("exited w/o changes");
                                break;
                        }
                    }
                    else print("history wasn't changed");
                    break While;

                default:
                    print("unknown option: " + option + "\n");
                    break;
            }
        }
    }
}