# The System Under Test: a Java main class, run with the 'java' interpreter below
executable:org.texttest.tutorial.logdump.LogDump

# Runs the classes Gradle compiled, in log_dump/build. Compile them first: '../gradlew testClasses' in the log_dump folder
interpreter:java -cp ${TEXTTEST_ROOT}/../../../build/classes/java/main

# Naming scheme to use for files for stdin,stdout and stderr
filename_convention_scheme:standard

# Expanded name to use for application
full_name:Log Dump

# Copy the test's log files into the sandbox, for the program to find through LOG_LOCATION (see environment.ld)
copy_test_path:logs

# Check what's in the archive the program made, using ReadDump in src/test/java
[collate_file]
dump:logs.zip
[end]

[collate_script]
dump:java -cp ${TEXTTEST_ROOT}/../../../build/classes/java/test org.texttest.tutorial.logdump.ReadDump
[end]

[run_dependent_text]
dump:{INTERNAL writedir}
[end]
