///usr/bin/env jbang "$0" "$@" ; exit $?

//REPOS central,centralSnapshots=https://central.sonatype.com/repository/maven-snapshots/

//DEPS org.asciidoctor:asciidoctorj-java:LATEST
//DEPS org.asciidoctor:asciidoctorj-java-cli:LATEST
//DEPS org.asciidoctor:asciidoctorj-api:LATEST

//JAVA 25+

import java.io.IOException;
import org.asciidoctor.cli.Invoker;

void main(String[] args) throws IOException {
    Invoker.main(args);
}
