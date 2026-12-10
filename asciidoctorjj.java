///usr/bin/env jbang "$0" "$@" ; exit $?

//REPOS central,centralSnapshots=https://central.sonatype.com/repository/maven-snapshots/

//DEPS org.asciidoctor:asciidoctorj-java:${jbang.app.version}
//DEPS org.asciidoctor:asciidoctorj-java-cli:${jbang.app.version}
//DEPS org.asciidoctor:asciidoctorj-api:${jbang.app.version}

//JAVA 25+

import java.io.IOException;
import org.asciidoctor.cli.Invoker;

void main(String[] args) throws IOException {
    Invoker.main(args);
}
