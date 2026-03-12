public class Runner {
    public static void main(String[] args) {
        TaskHandler handler = new EmailTaskHandler();
        handler.handle();
    }
}