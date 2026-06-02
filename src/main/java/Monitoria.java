import java.io.IOException;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;

public class Monitoria{
    public static void main(String[] args){
        String url = "https://venhasersafra.gupy.io/";
        try{
            Document doc = Jsoup.connect(url).get();
            String texto= doc.body().text().toLowerCase();
            boolean temEstagio= texto.contains("estágio") || texto.contains("estagio");
            boolean temTec= texto.contains("tecnologia") || texto.contains("tech") || texto.contains("desenvolvedor") || texto.contains("ti") || texto.contains("software");
            if (temEstagio && temTec){
                System.out.println("A empresa " + url + " tem vagas de estágio na área de tecnologia.");
                System.out.println("Entre " + url );
            } else {
                System.out.println("A empresa " + url + " não tem vagas de estágio na área de tecnologia.");
            }
        }
        catch (IOException e){
            System.out.println("Ocorreu um erro ao acessar a página: " + e.getMessage());
        }
    }
}


