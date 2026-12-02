# The System Under Test: a Java main class, run with the 'java' interpreter below
executable:org.texttest.tutorial.logdump.LogDump

# Runs the classes Gradle compiled, in log_dump/build. Compile them first: '../gradlew testClasses' in the log_dump folder
interpreter:java -cp ${TEXTTEST_ROOT}/../../../build/classes/java/main

# Naming scheme to use for files for stdin,stdout and stderr
filename_convention_scheme:standard

# Expanded name to use for application
full_name:Log Dump
