package interpreter.model.stmt;

import interpreter.exceptions.MyException;
import interpreter.exceptions.StatementException;
import interpreter.model.PrgState;
import interpreter.model.exp.IExp;
import interpreter.model.value.StringValue;

import java.io.IOException;

public record CloseRFileStmt(IExp exp) implements IStmt{
    @Override
    public PrgState execute(PrgState state) throws MyException
    {
        var symTable = state.getSymTable();
        if(!(exp.eval(symTable) instanceof StringValue fileName))
            throw new StatementException("closeFile: " + exp + " is not a string");
        var fileTable = state.getFileTable();
        if(!fileTable.isDefined(fileName))
            throw new StatementException("closeFile: " + fileName + " is not open");
        try{
            var reader = fileTable.lookup(fileName);
            reader.close();
            fileTable.remove(fileName);
        }catch(IOException e){
            throw new StatementException("closeFile: " + e.getMessage());
        }
        return state;
    }

    @Override
    public String toString()
    {
        return "closeRFile(" + exp +")";
    }
}
