javac -cp "lib/mssql-jdbc-13.2.1.jre11.jar" -d bin -sourcepath src src/GKH/Main.java

java -cp "lib/mssql-jdbc-13.2.1.jre11.jar;bin" GKH.Main

make sure tcp/ip protocol is enabled
add auth file to jdk 24 or 11 depends on your complier

jdbc:sqlserver://<SERVER_NAME>;databaseName=<DB_NAME>;integratedSecurity=true;
jdbc:sqlserver://localhost:1433;databaseName=DLKH;integratedSecurity=true;encrypt=false;
