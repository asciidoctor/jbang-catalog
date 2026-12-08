///usr/bin/env jbang "$0" "$@" ; exit $?

//REPOS central,centralSnapshots=https://central.sonatype.com/repository/maven-snapshots/

// The same list of JARs that appear in the asciidoctorj shell script
//DEPS org.asciidoctor:asciidoctorj-java:LATEST
//DEPS org.asciidoctor:asciidoctorj-java-cli:LATEST
//DEPS org.asciidoctor:asciidoctorj-api:LATEST

//JAVA 21+

import java.io.IOException;
import org.asciidoctor.cli.Invoker;

public class asciidoctorjj {
    public static void main(String[] args) throws IOException {
        Invoker.main(args);
    }
}
