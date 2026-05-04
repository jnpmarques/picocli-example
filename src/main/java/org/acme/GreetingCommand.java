package org.acme;

import picocli.CommandLine;
import picocli.CommandLine.Command;

@Command(name = "greeting", mixinStandardHelpOptions = true)
public class GreetingCommand implements Runnable {

    @CommandLine.Option(names = { "-e",
            "--env" }, required = true, defaultValue = "./.env", description = "Caminho para o arquivo de variáveis de ambiente (.sh).")
    String envFilePath;

    @CommandLine.Option(names = { "-o",
            "--out" }, required = true, defaultValue = "./out.sh", description = "Caminho para o arquivo de variáveis de ambiente (.sh).")
    String outputFilePath;


    @Override
    public void run() {
        System.out.printf("\n\n::::::::::::::: ENV File path is: %s and outputFilePath is %s \n\n\n", envFilePath, outputFilePath);
    }

}
