package interpreter.model.stmt;

import interpreter.exceptions.MyException;
import interpreter.exceptions.StatementException;
import interpreter.model.PrgState;
import interpreter.model.exp.IExp;
import interpreter.model.value.BoolValue;
import interpreter.model.value.IValue;

public record WhileStmt(IExp cond, IStmt body) implements IStmt {
    @Override
    public PrgState execute(PrgState state) throws MyException
    {
        if(!(cond.eval(state.getSymTable(), state.getHeap()) instanceof BoolValue(boolean val)))
            throw new StatementException("the condition does not return a boolean");
        if(val)
        {
            state.getExeStack().push(new WhileStmt(cond,body));
            state.getExeStack().push(body);
        }
        return state;
    }

    @Override
    public String toString()
    {
        return "(while (" + cond + ") " + body + ")";
    }
}
