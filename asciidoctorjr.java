///usr/bin/env jbang "$0" "$@" ; exit $?

//REPOS central,centralSnapshots=https://central.sonatype.com/repository/maven-snapshots/

// The same list of JARs that appear in the asciidoctorj shell script
//DEPS org.asciidoctor:asciidoctorj:${jbang.app.version}
//DEPS org.asciidoctor:asciidoctorj-api:${jbang.app.version}
//DEPS org.asciidoctor:asciidoctorj-cli:${jbang.app.version}
//DEPS org.asciidoctor:asciidoctorj-epub3:RELEASE
//DEPS org.asciidoctor:asciidoctorj-diagram:RELEASE
//DEPS org.asciidoctor:asciidoctorj-diagram-batik:RELEASE
//DEPS org.asciidoctor:asciidoctorj-diagram-ditaamini:RELEASE
//DEPS org.asciidoctor:asciidoctorj-diagram-plantuml:RELEASE
//DEPS org.asciidoctor:asciidoctorj-diagram-jsyntrax:RELEASE
//DEPS org.asciidoctor:asciidoctorj-pdf:RELEASE
//DEPS org.asciidoctor:asciidoctorj-revealjs:RELEASE

// Exclude these JARs, JBang will load them automatically
// --DEPS com.beust:jcommander:2.0
// --DEPS org.jruby:jruby-complete:9.4.14.0

//JAVA 11+

// Support Java 25+
//RUNTIME_OPTIONS -XX:+IgnoreUnrecognizedVMOptions
//RUNTIME_OPTIONS --enable-native-access=ALL-UNNAMED
//RUNTIME_OPTIONS --sun-misc-unsafe-memory-access=allow

import java.io.IOException;
import org.asciidoctor.cli.jruby.AsciidoctorInvoker;

public class asciidoctorjr {
    public static void main(String[] args) throws IOException {
        AsciidoctorInvoker.main(args);
    }
}
