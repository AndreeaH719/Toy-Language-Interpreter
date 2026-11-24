package interpreter.repository;

import interpreter.model.PrgState;
import interpreter.model.adt.MyDictionary;
import interpreter.model.adt.MyList;
import interpreter.model.adt.MyStack;
import interpreter.model.stmt.NopStmt;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class RepositoryTest {
    @TempDir
    Path dir;

    @Test
    void get_current_program()
    {
        PrgState state = PrgState.of(new NopStmt());

        Repository repo = new Repository(state, dir.resolve("log.txt").toString());
        assertSame(state, repo.getPrgList().getFirst());
    }

    @Test
    void allSectionsTest() throws Exception
    {
        PrgState state = PrgState.of(new NopStmt());
        Repository repo = new Repository(state, dir.resolve("log.txt").toString());

        repo.logPrgStateExec(state);

        String log = Files.readString(dir.resolve("log.txt"));

        assertTrue(log.contains("ExeStack:"));
        assertTrue(log.contains("SymTable:"));
        assertTrue(log.contains("Out:"));
        assertTrue(log.contains("FileTable:"));
    }
}
