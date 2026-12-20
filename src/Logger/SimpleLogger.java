package Logger;

public class SimpleLogger {

    /**
     * Prints given string and sets the caret on next line
     * @param logMessage String to print
     */
    public void logInfo(String logMessage) {
        System.out.println(logMessage);
    }

    /**
     * Prints given string with [ERR] prefix and exception cause. Sets the caret on next line
     * @param logMessage String to print
     * @param e Exception to get cause from
     */
    public void logError(String logMessage, Exception e) {
        System.out.printf("[ERR]: %s \nProbable cause: %s\n",
                logMessage,
                e.getMessage()
        );
    }
}
