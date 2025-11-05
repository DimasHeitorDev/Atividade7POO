package poo;

import java.util.*;
import java.io.*;

public class ExtrairInfo {
    public static List<Produto> extrair() {
        List<Produto> produtos = new ArrayList<>();

        FileReader file = null;
        BufferedReader buffer = null;

        try {
            file = new FileReader("produtos.csv");
            buffer = new BufferedReader(file);

            buffer.readLine();
            String linha;

            while ((linha = buffer.readLine()) != null) {
                String[] info = linha.split(",");

                Produto produto = new Produto(info[1], Double.parseDouble(info[2]), info[3], Integer.parseInt(info[4]), info[0]);
                produtos.add(produto);

            }
        } catch (IOException e) {
            System.out.println("Erro ao abrir o arquivo -> " + e);
        } finally {
            try {
                file.close();
            } catch (IOException e) {
                System.out.println("Erro ao fechar o arquivo -> " + e);
            } catch (NullPointerException e) {
                System.out.println("Arquivo não foi inicializado -> " + e);
            }
        }
        return produtos;
    }
}