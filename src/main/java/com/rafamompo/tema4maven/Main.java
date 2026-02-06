package com.rafamompo.tema4maven;

import com.github.lalyos.jfiglet.FigletFont;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws IOException {

        String texto = "Rafa Mompó";
        String banner = FigletFont.convertOneLine(texto);
        System.out.println(banner);

        String[] lineasBanner = banner.split("\n");
        List<String> listaLineas = new ArrayList<>();

        // Añadir banner línea por línea
        for (int i = 0; i < lineasBanner.length; i++) {
            listaLineas.add(lineasBanner[i]);
        }

        //AÑADO MI CURRICULUM VITAE IMAGINARIO
        listaLineas.add("");
        listaLineas.add("Curriculum Vitae:");
        listaLineas.add("Formación: Grado superior DAW");
        listaLineas.add("Experiencia: 2 años en desarrollo Java");
        listaLineas.add("Habilidades: Java, Maven, Gradle, SQL");
        listaLineas.add("Proyectos: Aplicaciones web y escritorio");
        listaLineas.add("Idiomas: Español (nativo), Inglés (B2), Valenciano (nativo)");
        listaLineas.add("Intereses: Inteligencia Artificial y Videojuegos");
        listaLineas.add("Certificaciones: Oracle Java Programmer");
        listaLineas.add("Objetivo: Mejorar como desarrollador full stack");
        listaLineas.add("Contacto: rafa@gmail.com");

        // 3. Crear pantalla con Lanterna
        // -------------------------------
        Screen pantalla = new DefaultTerminalFactory().createScreen();
        pantalla.startScreen();
        pantalla.setCursorPosition(null);

        //Crear animacion hacia arriba:

        int yOffset = pantalla.getTerminalSize().getRows();

        while (true) {
            drawFrame(pantalla, listaLineas, yOffset);
            try {
                Thread.sleep(200);
            }catch (InterruptedException ignorada){}
            yOffset--;
        }


    }
    private static void drawFrame(Screen pantalla, List<String> lineasBanner, int yOffset)
            throws IOException {

        TerminalSize size = pantalla.getTerminalSize();
        int width = size.getColumns();
        int height = size.getRows();


        pantalla.clear();
        TextGraphics tg = pantalla.newTextGraphics();

        for (int i = 0; i < lineasBanner.size(); i++) {
            int y = yOffset + i;
            if (y < 0 || y >= height) continue;

            String line = lineasBanner.get(i);

            // Centrado horizontal (opcional)
            int x = Math.max(0, (width - line.length()) / 2);
            if (x >= width) continue;

            // Recorte simple si se sale por la derecha
            String visible = (line.length() > width) ? line.substring(0, width) : line;

            tg.putString(x, y, visible);
        }

        pantalla.refresh();
    }
}