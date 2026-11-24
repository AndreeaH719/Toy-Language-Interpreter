package interpreter.model.stmt;

import interpreter.exceptions.MyException;
import interpreter.exceptions.StatementException;
import interpreter.model.PrgState;
import interpreter.model.exp.IExp;
import interpreter.model.value.IValue;
import interpreter.model.value.RefValue;

import java.util.Optional;

public record WriteHeapStmt(String varName, IExp exp) implements IStmt {
    @Override
    public Optional<PrgState> execute(PrgState state) throws MyException
    {
        var symTable = state.getSymTable();
        var heap = state.getHeap();

        if(!symTable.isDefined(varName))
            throw new StatementException( "wH: " + varName + " is not declared");

        IValue variable = symTable.lookup(varName);

        if(!(variable instanceof RefValue ref))
            throw new StatementException( "wH: " + varName + " is not a reference");

        IValue value = exp.eval(symTable,heap);

        if(!value.getType().equals(ref.locationType()))
            throw new StatementException( "wH: type mismatch");

        heap.update(ref.address(), value);
        return Optional.empty();
    }

    @Override
    public String toString() {
        return "wH(" + varName + ", " + exp + ")";
    }
}
