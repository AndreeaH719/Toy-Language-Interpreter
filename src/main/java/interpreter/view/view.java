package interpreter.view;

import interpreter.controller.Controller;
import interpreter.exceptions.MyException;
import interpreter.model.PrgState;
import interpreter.model.adt.MyDictionary;
import interpreter.model.adt.MyHeap;
import interpreter.model.adt.MyList;
import interpreter.model.adt.MyStack;
import interpreter.model.stmt.IStmt;
import interpreter.repository.Repository;

import java.util.Scanner;

public class view {
    public void run()
    {
        Scanner scanner = new Scanner(System.in);

        while(true)
        {
            System.out.println("1.EX1");
            System.out.println("2.EX2");
            System.out.println("3.EX3");
            System.out.println("4.Exit");

            System.out.print("choose: ");

            try{
                int choice = scanner.nextInt();
                if(choice == 4) break;

                IStmt program = switch(choice)
                {
                    case 1 -> Examples.EX1;
                    case 2 -> Examples.EX2;
                    case 3 -> Examples.EX3;
                    default -> throw new RuntimeException("unknown command");
                };
                PrgState state = new PrgState(new MyStack<>(), new MyDictionary<>(), new MyList<>(),new MyDictionary<>(),new MyHeap(), program);
                Controller controller = new Controller(new Repository(state, "log1.txt"), true);
                controller.allStep();
                System.out.println("output: " + state.getOut());
            }catch(MyException e)
            {
                System.out.println("error: " + e.getMessage());
            }catch(Exception e)
            {
                System.out.println("invalid option");
                scanner.nextLine();
            }
        }
    }
}
