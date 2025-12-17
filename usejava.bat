rem @echo off
SET PATH="C:\Program Files\BlueJ\jdk\bin";%PATH%
cd "C:\Program Files\BlueJ\jdk\bin"
javadoc -d userdoc -author -version *.java
javadoc -d progdoc -author -version -private -linksource *.java
pause "ok"