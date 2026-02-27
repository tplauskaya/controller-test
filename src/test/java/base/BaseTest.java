package base;

import org.testng.annotations.BeforeMethod;
import service.IPlayerService;
import service.PlayerService;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class BaseTest {

    public static final Set<String> THREAD_NAMES = ConcurrentHashMap.newKeySet();

    protected IPlayerService playerService;

    @BeforeMethod
    public void setUp() {
        playerService = PlayerService.getInstance();
        THREAD_NAMES.add(Thread.currentThread().getName());
    }
}
