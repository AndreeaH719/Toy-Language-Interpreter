package interpreter.model.stmt;

import interpreter.exceptions.StatementException;
import interpreter.model.PrgState;
import interpreter.model.adt.MyDictionary;
import interpreter.model.adt.MyList;
import interpreter.model.adt.MyStack;
import interpreter.model.exp.ValueExp;
import interpreter.model.value.IntValue;
import interpreter.model.value.StringValue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.BufferedReader;
import java.io.StringReader;

import static org.junit.jupiter.api.Assertions.assertThrows;

public class OpenRFileStmtTest {
    private PrgState state;

    @BeforeEach
    void setUp()
    {
        state = PrgState.of(new NopStmt());
    }

    @Test
    void fNotString()
    {
        IStmt stmt = new OpenRFileStmt(new ValueExp(new IntValue(81)));
        assertThrows(StatementException.class, () -> stmt.execute(state));
    }

    @Test
    void fAlreadyOpen() throws Exception
    {
        StringValue fileName = new StringValue("test.in");
        state.getFileTable().put(fileName, new BufferedReader(new StringReader("81\n12")));

        IStmt stmt = new OpenRFileStmt(new ValueExp(fileName));

        assertThrows(StatementException.class, () -> stmt.execute(state));
    }

    @Test
    void fNotExist()
    {
        IStmt stmt = new OpenRFileStmt(new ValueExp(new StringValue("not_exist.txt")));
        assertThrows(StatementException.class, () -> stmt.execute(state));
    }
}
