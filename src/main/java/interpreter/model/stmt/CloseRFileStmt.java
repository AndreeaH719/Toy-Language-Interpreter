package interpreter.model.stmt;

import interpreter.exceptions.MyException;
import interpreter.exceptions.StatementException;
import interpreter.exceptions.TypeCheckException;
import interpreter.model.PrgState;
import interpreter.model.adt.IDictionary;
import interpreter.model.exp.IExp;
import interpreter.model.type.IType;
import interpreter.model.type.IntType;
import interpreter.model.type.StringType;
import interpreter.model.value.StringValue;

import java.io.IOException;
import java.util.Optional;

public record CloseRFileStmt(IExp exp) implements IStmt{
    @Override
    public Optional<PrgState> execute(PrgState state) throws MyException
    {
        var symTable = state.getSymTable();
        var heap = state.getHeap();
        if(!(exp.eval(symTable,heap) instanceof StringValue fileName))
            throw new StatementException("closeRFile: " + exp + " is not a string");
        var fileTable = state.getFileTable();
        if(!fileTable.isDefined(fileName))
            throw new StatementException("closeRFile: " + fileName + " is not open");
        try{
            var reader = fileTable.lookup(fileName);
            reader.close();
            fileTable.remove(fileName);
        }catch(IOException e){
            throw new StatementException("closeRFile: " + e.getMessage());
        }
        return Optional.empty();
    }

    @Override
    public IDictionary<String, IType> typecheck(IDictionary<String, IType> typeEnv) throws MyException
    {
        if(!exp.typecheck(typeEnv).equals(new StringType()))
            throw new TypeCheckException("close: expression " + exp + " is not a string");
        return typeEnv;
    }

    @Override
    public String toString()
    {
        return "closeRFile(" + exp +")";
    }
}
