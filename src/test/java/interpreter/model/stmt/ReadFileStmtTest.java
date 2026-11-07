package interpreter.model.stmt;

import interpreter.exceptions.StatementException;
import interpreter.model.PrgState;
import interpreter.model.exp.ValueExp;
import interpreter.model.value.BoolValue;
import interpreter.model.value.IntValue;
import interpreter.model.value.StringValue;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.StringReader;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertThrows;


public class ReadFileStmtTest {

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
    void lineNotInteger() throws Exception
    {
        state.getSymTable().put("a", new IntValue(0));
        Path file = tempDir.resolve("test.in");
        Files.writeString(file, "abc");
        StringValue fileName = new StringValue(file.toString());
        ValueExp fileExp = new ValueExp(fileName);
        new OpenRFileStmt(fileExp).execute(state);
        //state.getFileTable().put(fileName, new BufferedReader(new FileReader(file.toFile())));
        IStmt stmt = new ReadFileStmt(fileExp, "a");
        assertThrows(StatementException.class, () -> stmt.execute(state));
    }

    @Test
    void ioError() throws Exception
    {
        state.getSymTable().put("a", new IntValue(0));
        Path file = tempDir.resolve("test.in");
        Files.writeString(file, "81");
        StringValue fileName = new StringValue(file.toString());
        BufferedReader reader = new BufferedReader(new FileReader(file.toFile()));
        reader.close();
        state.getFileTable().put(fileName, reader);
        IStmt stmt = new ReadFileStmt(new ValueExp(fileName), "a");;
        assertThrows(StatementException.class, () -> stmt.execute(state));
    }
}
