# Build and run via Maven (manages JavaFX 21 SDK automatically)
all:
	mvn compile

run:
	mvn javafx:run

jar:
	./buildJar.sh

native:
	./buildNative.sh

installer:
	./buildInstaller.sh

clean:
	mvn clean

clean:
	rm -rf bin/*