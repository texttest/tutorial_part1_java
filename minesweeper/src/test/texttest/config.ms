# The System Under Test: a Java main class, run with the 'java' interpreter below
executable:org.texttest.tutorial.minesweeper.Minesweeper

# Runs the classes Gradle compiled, in minesweeper/build. Compile them first: '../gradlew classes' in the minesweeper folder
interpreter:java -cp ${TEXTTEST_ROOT}/../../../build/classes/java/main

# Naming scheme to use for files for stdin,stdout and stderr
filename_convention_scheme:standard

# Expanded name to use for application
full_name:Minesweeper
