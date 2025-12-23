javac -d bin -cp "lib/*" $(find src -name "*.java")
java -cp bin:lib/* Main

