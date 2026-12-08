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
	static class FocusedPitest extends Pitest {
		private final Collection<String> testClasses;

		public FocusedPitest(final Collection<String> testClasses) {
			this.testClasses = testClasses;
		}

		@Override
		void execute() {
			for (String testClass : testClasses) {
				// TODO
			}
		}
	}

	static class PlainPitest extends Pitest {
		@Override
		void execute() {
			// TODO Auto-generated method stub
		}
	}

	abstract void execute();

	static Pitest of(final OrderedCollection<String> arguments) {
		if (arguments.isEmpty()) {
			return new PlainPitest();
		} else {
			ModifiableCollection<String> testClasses = ModifiableCollection.of(DISTINCT_ELEMENTS);
			for (String argument : arguments) {
				if ("-g".equals(argument)) {
					OrderedCollection<String> gitChanges = executeBashCommand(
							"git status -s | awk '/\\.java$/ {print $2}'");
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
}
