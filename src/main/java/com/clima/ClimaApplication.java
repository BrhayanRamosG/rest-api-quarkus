package com.clima;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.annotations.QuarkusMain;

@QuarkusMain
public class ClimaApplication {

    public static void main(String[] args) {
        Quarkus.run(args);
    }
}
