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
import interpreter.model.value.IntValue;
import interpreter.model.value.StringValue;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.Optional;

public record ReadFileStmt(IExp exp, String varName) implements IStmt {
    @Override
    public Optional<PrgState> execute(PrgState state) throws MyException
    {
        var symTable = state.getSymTable();
        var heap = state.getHeap();
        if(!symTable.isDefined(varName))
            throw new StatementException("readFile: " + varName + " is not defined");
        if(!(symTable.lookup(varName) instanceof IntValue))
            throw new StatementException("readFile: " + varName + " is not an int");
        if(!(exp.eval(symTable,heap) instanceof StringValue fileName))
            throw new StatementException("readFile: " + exp + " is not a string");
        var fileTable = state.getFileTable();
        if(!fileTable.isDefined(fileName))
            throw new StatementException("readFile: " + fileName + " is not open");

        try{
            BufferedReader reader = fileTable.lookup(fileName);
            String line = reader.readLine();
            int val;
            if(line == null) val = 0;
            else val = Integer.parseInt(line.strip());

            symTable.update(varName, new IntValue(val));
        }catch(IOException e)
        {
            throw new StatementException("readFile: " + e.getMessage());
        }catch(NumberFormatException e)
        {
            throw new StatementException("readFile: line is not an integer");
        }
        return Optional.empty();
    }

    @Override
    public IDictionary<String, IType> typecheck(IDictionary<String, IType> typeEnv) throws MyException
    {
        if(!typeEnv.isDefined(varName))
            throw new TypeCheckException("rd: variable " + varName + " is not declared");
        if(!exp.typecheck(typeEnv).equals(new StringType()))
            throw new TypeCheckException("rd: expression " + exp + " is not a string");
        IType typeVar = typeEnv.lookup(varName);
        if(!typeVar.equals(new IntType()))
            throw new TypeCheckException("rd: variable " + varName + " is not an int");
        return typeEnv;
    }

    @Override
    public String toString()
    {
        return "readFile(" + exp + "," + varName + ")";
    }
}
