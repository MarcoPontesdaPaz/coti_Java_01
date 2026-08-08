package br.dev.ocram.utilities;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;

public class GenericFileWriter {

    public Boolean  writeFile (File file, Object objeto) {

        if (file.getParentFile() == null) {

        } else if (file.getParentFile().exists()) {
            //
        } else if (!file.getParentFile().mkdirs()) {
            return false;
        }

        try (BufferedWriter bw = new BufferedWriter (new FileWriter(file, true))) {

            bw.write(objeto.toString());
            bw.newLine();

            return true;

        } catch (Exception e) {
            System.out.println(e.getMessage());
            return false;
        }
    }
}