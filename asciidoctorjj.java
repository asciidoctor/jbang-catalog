///usr/bin/env jbang "$0" "$@" ; exit $?

//REPOS central,centralSnapshots=https://central.sonatype.com/repository/maven-snapshots/

// The same list of JARs that appear in the asciidoctorj shell script
// Use LATEST during development and once released use the RELEASE version tag
//DEPS org.asciidoctor:asciidoctorj-java:4.0.0-SNAPSHOT
//DEPS org.asciidoctor:asciidoctorj-java-cli:4.0.0-SNAPSHOT
//DEPS org.asciidoctor:asciidoctorj-api:3.0.1
//DEPS org.asciidoctor:asciidoctorj-epub3:2.2.0
//DEPS org.asciidoctor:asciidoctorj-diagram:3.2.1
//DEPS org.asciidoctor:asciidoctorj-diagram-batik:1.19
//DEPS org.asciidoctor:asciidoctorj-diagram-ditaamini:1.0.3
//DEPS org.asciidoctor:asciidoctorj-diagram-plantuml:1.2026.2
//DEPS org.asciidoctor:asciidoctorj-diagram-jsyntrax:1.38.2
//DEPS org.asciidoctor:asciidoctorj-pdf:2.3.28
//DEPS org.asciidoctor:asciidoctorj-revealjs:6.0.1

//JAVA 21+

// Support Java 25+
//RUNTIME_OPTIONS -XX:+IgnoreUnrecognizedVMOptions
//RUNTIME_OPTIONS --enable-native-access=ALL-UNNAMED
//RUNTIME_OPTIONS --sun-misc-unsafe-memory-access=allow

import java.io.IOException;
import org.asciidoctor.cli.Invoker;

public class asciidoctorjj {
    public static void main(String[] args) throws IOException {
        Invoker.main(args);
    }
}
