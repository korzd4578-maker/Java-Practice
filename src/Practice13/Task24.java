package Practice13;
import java.util.HashMap;
public class Task24 {
    public static void main(String[] args) {
        HashMap<String, Command> commands = new HashMap<>();
        commands.put("/help", new HelpCommand());
        commands.put("/status", new StatusCommand());
        commands.put("/version", new VersionCommand());

        String[] input = {"/help", "/status", "/unknown", "/version"};
        for (String name : input) {
            Command cmd = commands.get(name);
            if (cmd != null) {
                cmd.execute();
            } else {
                System.out.println("Команда не розпізнана: " + name);
            }
        }
    }
}

interface Command {
    void execute();
}

class HelpCommand implements Command {
    @Override
    public void execute() {
        System.out.println("[HELP] Доступні команди: /help, /status, /version");
    }
}

class StatusCommand implements Command {
    @Override
    public void execute() {
        System.out.println("[STATUS] Всі сервіси працюють у штатному режимі.");
    }
}

class VersionCommand implements Command {
    @Override
    public void execute() {
        System.out.println("[VERSION] Версія системи: 2.4.1");
    }
}
