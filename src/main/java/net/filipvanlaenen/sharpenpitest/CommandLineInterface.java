package net.filipvanlaenen.sharpenpitest;

import net.filipvanlaenen.kolektoj.OrderedCollection;

/**
 * Class implementing a command line interface.
 */
public final class CommandLineInterface {
    /**
     * Private constructor to prevent instantiation of this utility class.
     */
    private CommandLineInterface() {
    }

    /**
     * The main entry point for the command line interface.
     *
     * @param args The arguments.
     */
    public static void main(final String[] args) {
        if (args.length < 1) {
            printUsage();
            return;
        }
        OrderedCollection<String> arguments = OrderedCollection.of(args);
        Command command = Command.valueOf(arguments.getAt(0).toUpperCase());
        OrderedCollection<String> subarguments = OrderedCollection.of(arguments, 1, arguments.size());
        command.execute(subarguments);
    }

    /**
     * Prints the usage to the command line.
     */
    private static void printUsage() {
        System.out.println("Usage:");
        System.out.println("  pitest");
        System.out.println("  pitest -g");
        System.out.println("  pitest <class-name>+");
    }

    /**
     * Enumeration with the available commands.
     */
    public enum Command {
        /**
         * Command to run pitest.
         */
        PITEST {
            @Override
            void execute(final OrderedCollection<String> arguments) {
                Pitest.of(arguments).execute();
            }
        };

        /**
         * Executes the command, passing the arguments from the command line.
         *
         * @param arguments The arguments from the command line.
         */
        abstract void execute(OrderedCollection<String> arguments);
    }
}
