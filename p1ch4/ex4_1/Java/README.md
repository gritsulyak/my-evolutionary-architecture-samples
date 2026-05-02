# Jdepend demo for book, tested in 2026:

### Run tests 
from ide or do  
mvn clean install.

### Download jdepend
https://github.com/clarkware/jdepend/releases/tag/2.10 

unpack into the $HOME/bin and run:

../bin/jdepend/jdepend-2.10$ export CLASSPATH=$CLASSPATH:$HONE/bin/jdepend/jdepend-2.10/lib/jdepend-2.10.jar
:~/bin/jdepend/jdepend-2.10$ java  -Dsun.java2d.uiScale=3.0 jdepend.swingui.JDepend $HOME/github/my-evolutionary-architecture-samples/p1ch4/ex4_1/Java/target/classes


