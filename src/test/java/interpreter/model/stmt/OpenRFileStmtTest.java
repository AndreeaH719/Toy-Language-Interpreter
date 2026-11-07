package interpreter.model.stmt;

import interpreter.exceptions.StatementException;
import interpreter.model.PrgState;
import interpreter.model.adt.MyDictionary;
import interpreter.model.adt.MyList;
import interpreter.model.adt.MyStack;
import interpreter.model.exp.ValueExp;
import interpreter.model.value.IntValue;
import interpreter.model.value.StringValue;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.BufferedReader;
import java.io.StringReader;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertThrows;

public class OpenRFileStmtTest {

    @TempDir
    Path tempDir;

    private PrgState state;

    @BeforeEach
    void setUp()
    {
        state = PrgState.of(new NopStmt());
    }

    @AfterEach
    void tearDown() throws Exception {
        for (var file : state.getFileTable().toMap().keySet()) {
            state.getFileTable().lookup(file).close();
        }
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
        Path file = tempDir.resolve("test.in");
        Files.writeString(file, "81\n");
        ValueExp f = new ValueExp(new StringValue(file.toString()));

        new OpenRFileStmt(f).execute(state);

        assertThrows(StatementException.class, () -> new OpenRFileStmt(f).execute(state));
        //new CloseRFileStmt(f).execute(state);
    }

    @Test
    void fNotExist()
    {
        Path file = tempDir.resolve("not_exist.txt");
        IStmt stmt = new OpenRFileStmt(new ValueExp(new StringValue(file.toString())));
        assertThrows(StatementException.class, () -> stmt.execute(state));

    }
}
