package com.ranoa.view;

import javafx.scene.Parent;

//Toda pantalla solo necesita saber construir su contenido
public interface Screen {
    Parent build();
}
