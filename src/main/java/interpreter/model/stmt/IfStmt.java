package interpreter.model.stmt;

import interpreter.exceptions.ExpressionException;
import interpreter.exceptions.MyException;
import interpreter.model.PrgState;
import interpreter.model.exp.IExp;
import interpreter.model.value.BoolValue;

import java.util.Optional;

public record IfStmt(IExp cond, IStmt thenS, IStmt elseS) implements IStmt{
    @Override
    public Optional<PrgState> execute(PrgState state) throws MyException
    {
        if(!(cond.eval(state.getSymTable(), state.getHeap()) instanceof BoolValue(boolean val)))
            throw  new ExpressionException("the condition is not bool");

        if(val) state.getExeStack().push(thenS);
        else state.getExeStack().push(elseS);

        return Optional.empty();
    }

    @Override
    public String toString()
    {
        return "if(" + cond + ") then " + thenS + " else " + elseS;
    }
}
