package interpreter.controller;

import interpreter.exceptions.MyException;
import interpreter.exceptions.StatementException;
import interpreter.model.PrgState;
import interpreter.model.stmt.IStmt;
import interpreter.repository.IRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.*;
import java.util.stream.Collectors;

import static interpreter.controller.GarbageCollector.*;


public class Controller {
    private final IRepository repo;
    private boolean displayflag;
    private ExecutorService executor;

    public Controller(IRepository repo, boolean displayflag)
    {
        this.repo = repo;
        this.displayflag = displayflag;
    }

    List<PrgState> removeCompletePrg(List<PrgState> inPrgList)
    {
        return inPrgList.stream().filter(PrgState::isNotCompleted).collect(Collectors.toList());

    }

    void oneStepForAllPrg(List<PrgState> prgList) throws MyException,InterruptedException
    {
        for(PrgState prg:prgList) repo.logPrgStateExec(prg);
        List<Callable<Optional<PrgState>>> callList = prgList.stream()
                .map(p->(Callable<Optional<PrgState>>) p::oneStep)
                .toList();

        List<PrgState> newPrgList = new ArrayList<>();
        for(Future<Optional<PrgState>> future : executor.invokeAll(callList))
        {
            try{
                future.get().ifPresent(newPrgList::add);
            }catch(ExecutionException e)
            {
                if(e.getCause() instanceof MyException me) throw me;
                throw new MyException("unexpected error: " + e.getCause());
            }
        }
        prgList.addAll(newPrgList);

        for(PrgState prg:prgList) repo.logPrgStateExec(prg);
        repo.setPrgList(prgList);
    }

    private void display(PrgState state)
    {
        if(displayflag) System.out.println(state);
    }


    /*public void allStep() throws MyException {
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
    }*/

    public void allStep() throws MyException,InterruptedException
    {
        executor = Executors.newFixedThreadPool(2);
        try{
            List<PrgState> prgList = removeCompletePrg(repo.getPrgList());
            while(!prgList.isEmpty())
            {
                collectGarbage(prgList);
                oneStepForAllPrg(prgList);
                prgList = removeCompletePrg(repo.getPrgList());
            }
        }finally {
            executor.shutdownNow();
        }
    }
}
