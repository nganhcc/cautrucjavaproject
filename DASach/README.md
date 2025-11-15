"jdbc:sqlserver://localhost:1433;databaseName=DLKH;integratedSecurity=true;encrypt=false;";
javac -cp "lib/mssql-jdbc-13.2.1.jre11.jar" -d bin -sourcepath src src/GSach/Main.java

java -cp "lib/mssql-jdbc-13.2.1.jre11.jar;bin" GSach.Main
