package interpreter.model.stmt;

import interpreter.exceptions.StatementException;
import interpreter.model.PrgState;
import interpreter.model.exp.ValueExp;
import interpreter.model.value.BoolValue;
import interpreter.model.value.IntValue;
import interpreter.model.value.StringValue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.BufferedReader;
import java.io.StringReader;

import static org.junit.jupiter.api.Assertions.assertThrows;


public class ReadFileStmtTest {
    private PrgState state;

    @BeforeEach
    void setUp()
    {
        state = PrgState.of(new NopStmt());
    }

    @Test
    void varNotDecl()
    {
        IStmt stmt = new ReadFileStmt(new ValueExp(new StringValue("test.in")), "a");
        assertThrows(StatementException.class, () -> stmt.execute(state));
    }

    @Test
    void varNotInt()
    {
        state.getSymTable().put("a", new BoolValue(true));
        IStmt stmt = new ReadFileStmt(new ValueExp(new StringValue("test.in")), "a");
        assertThrows(StatementException.class, () -> stmt.execute(state));

    }

    @Test
    void fileNotString()
    {
        state.getSymTable().put("a", new IntValue(81));
        IStmt stmt = new ReadFileStmt(new ValueExp(new IntValue(12)), "a");
        assertThrows(StatementException.class, () -> stmt.execute(state));
    }

    @Test
    void fileNotInTable()
    {
        state.getSymTable().put("a", new IntValue(81));
        IStmt stmt = new ReadFileStmt(new ValueExp(new StringValue("test.in")), "a");
        assertThrows(StatementException.class, () -> stmt.execute(state));
    }

    @Test
    void lineNotInteger()
    {
        state.getSymTable().put("a", new IntValue(0));
        StringValue fileName = new StringValue("test.in");
        state.getFileTable().put(fileName, new BufferedReader(new StringReader("abc")));
        IStmt stmt = new ReadFileStmt(new ValueExp(fileName), "a");;
        assertThrows(StatementException.class, () -> stmt.execute(state));
    }

    @Test
    void ioError() throws Exception
    {
        state.getSymTable().put("a", new IntValue(0));
        StringValue fileName = new StringValue("test.in");
        BufferedReader reader = new BufferedReader(new StringReader("81"));
        reader.close();
        state.getFileTable().put(fileName, reader);
        IStmt stmt = new ReadFileStmt(new ValueExp(fileName), "a");;
        assertThrows(StatementException.class, () -> stmt.execute(state));
    }
}
