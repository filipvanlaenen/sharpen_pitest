package net.filipvanlaenen.sharpenpitest;

import static net.filipvanlaenen.kolektoj.Collection.ElementCardinality.DISTINCT_ELEMENTS;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

import net.filipvanlaenen.kolektoj.Collection;
import net.filipvanlaenen.kolektoj.ModifiableCollection;
import net.filipvanlaenen.kolektoj.ModifiableOrderedCollection;
import net.filipvanlaenen.kolektoj.OrderedCollection;

/**
 * Class running the Pitest command.
 */
abstract class Pitest {
    /**
     * A focused version of Pitest, i.e. running Pitest against one or more test classes.
     */
    private static final class FocusedPitest extends Pitest {
        /**
         * The collection of test classes to run Pitest against.
         */
        private final Collection<String> testClasses;

        /**
         * Constructor taking the collection of test classes as its argument.
         *
         * @param testClasses
         */
        private FocusedPitest(final Collection<String> testClasses) {
            this.testClasses = Collection.of(testClasses);
        }

        /**
         * Runs Pitest focused against each of the specified test classes.
         */
        @Override
        void execute() {
            for (String testClass : testClasses) {
                execute(testClass);
            }
        }

        /**
         * Runs Pitest focused against the specified test class.
         *
         * @param testClass The test class to focus Pitest on.
         */
        private void execute(final String testClass) {
            // TODO
        }
    }

    /**
     * The general version of Pitest, running Pitest on the project as a whole.
     */
    static final class PlainPitest extends Pitest {
        /**
         * Runs Pitest on the project as a whole.
         */
        @Override
        void execute() {
            executeBashCommand("mvn clean install");
            executeBashCommand("mvn org.pitest:pitest-maven:mutationCoverage");
            // TODO: Create a directory to store the report: mkdir -p ../${dirname}-pit-reports/
            // TODO: Move the report: mv target/pit-reports/* ../${dirname}-pit-reports/
        }
    }

    /**
     * Executes a Bash command and returns the output as an ordered collection of Strings.
     *
     * @param bashCommand The Bash command to execute.
     * @return The output as an ordered collection of Strings.
     */

    private static OrderedCollection<String> executeBashCommand(final String bashCommand) {
        ProcessBuilder processBuilder = new ProcessBuilder("bash", "-c", bashCommand);
        ModifiableOrderedCollection<String> result = ModifiableOrderedCollection.empty();
        try {
            Process process = processBuilder.start();
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    result.addLast(line);
                }
            }
            int exitCode = process.waitFor();
            System.out.println("Exited with code: " + exitCode); // TODO
        } catch (IOException e) {
            System.err.println("Failed to start process: " + e.getMessage()); // TODO
        } catch (InterruptedException e) {
            System.err.println("Process was interrupted: " + e.getMessage()); // TODO
            Thread.currentThread().interrupt();
        }
        return result;
    }

    /**
     * Creates a new instance of Pitest according to the provided subarguments form the command line.
     *
     * @param subarguments The subarguments from the command line.
     * @return A new instance of Pitest.
     */
    static Pitest of(final OrderedCollection<String> subarguments) {
        if (subarguments.isEmpty()) {
            return new PlainPitest();
        } else {
            ModifiableCollection<String> testClasses = ModifiableCollection.of(DISTINCT_ELEMENTS);
            for (String argument : subarguments) {
                if ("-g".equals(argument)) {
                    OrderedCollection<String> gitChanges =
                            executeBashCommand("git status -s | awk '/\\.java$/ {print $2}'");
                    for (String gitChange : gitChanges) {
                        // TODO
                        /**
                         * filename="$(basename -- $change .java)"
                         */
                    }
                } else {
                    testClasses.add(argument);
                }
            }
            return new FocusedPitest(testClasses);
        }
    }

    /**
     * Runs Pitest.
     */
    abstract void execute();
}
