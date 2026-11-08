package interpreter.model.stmt;

import interpreter.exceptions.StatementException;
import interpreter.model.PrgState;
import interpreter.model.exp.ValueExp;
import interpreter.model.value.IntValue;
import interpreter.model.value.StringValue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.BufferedReader;
import java.io.StringReader;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;


public class CloseRFileStmtTest {

    @TempDir
    Path tempDir;

    private PrgState state;

    @BeforeEach
    void setUp()
    {
        state = PrgState.of(new NopStmt());
    }

    @Test
    void fNotString()
    {
        IStmt stmt = new CloseRFileStmt(new ValueExp(new IntValue(81)));
        assertThrows(StatementException.class, () -> stmt.execute(state));
    }

    @Test
    void fNotOpen()
    {
        Path file = tempDir.resolve("test.in");
        IStmt stmt = new CloseRFileStmt(new ValueExp(new StringValue(file.toString())));
        assertThrows(StatementException.class, () -> stmt.execute(state));
    }

    @Test
    void removeFromFileTable() throws Exception
    {
        Path file = tempDir.resolve("test.in");
        Files.writeString(file, "81\n");

        StringValue fileName = new StringValue(file.toString());
        ValueExp exp = new ValueExp(fileName);

        new OpenRFileStmt(exp).execute(state);
        new CloseRFileStmt(exp).execute(state);

        assertFalse(state.getFileTable().isDefined(fileName));
    }


}
