package meuprojeto;

import java.io.*;

public class GeradorDeArquivoTXT implements GeradorDeArquivo {
    public void gera(String conteudo) {
        try {
            PrintStream saida = new PrintStream("arquivo.txt");
            saida.println(conteudo);
            saida.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }
}