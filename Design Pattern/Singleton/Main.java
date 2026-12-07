package SingletonImp;

import SingletonImp.Logger;

import SingletonImp.Singleton;

public class Main {
    public static void main(String[] args) {

        Logger logger = Logger.getInstance();

        logger.error("Error message...");
        logger.info("Info message...");
        logger.warning("Warning message...");

        Logger anotherLogger = Logger.getInstance();
        System.out.println(logger == anotherLogger);
    }
}
