package interpreter.controller;

import interpreter.exceptions.MyException;
import interpreter.exceptions.StatementException;
import interpreter.model.PrgState;
import interpreter.model.stmt.IStmt;
import interpreter.repository.IRepository;

import static interpreter.controller.GarbageCollector.*;


public class Controller {
    private final IRepository repo;
    private boolean displayflag;

    public Controller(IRepository repo, boolean displayflag)
    {
        this.repo = repo;
        this.displayflag = displayflag;
    }

    private void display(PrgState state)
    {
        if(displayflag) System.out.println(state);
    }


    public void allStep() throws MyException {
        PrgState prg = repo.getPrgList().getFirst();
        repo.logPrgStateExec(prg);
        //display(prg);
        while (!prg.getExeStack().isEmpty()) {
            prg.oneStep();
            repo.logPrgStateExec(prg);
            prg.getHeap().setContent(safeGarbageCollector(
                    getAddrFromSymTable(prg.getSymTable().toMap().values()),
                    prg.getHeap().getContent()));
            repo.logPrgStateExec(prg);
            display(prg);
        }
    }


}
