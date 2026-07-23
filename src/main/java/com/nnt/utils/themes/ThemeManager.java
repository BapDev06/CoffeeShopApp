/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.nnt.utils.themes;

import javafx.scene.Scene;

/**
 *
 * @author HOME
 */
public class ThemeManager {
    private static ThemeAbstractFactory currentTheme = new LightFactory(); // mặc định

    public static void setTheme(ThemeAbstractFactory theme) {
        currentTheme = theme;
    }

    public static void applyTheme(Scene scene) {
        scene.getStylesheets().clear();
        scene.getStylesheets().add(ThemeManager.class.getResource(currentTheme.getStyleSheet()).toExternalForm());
    }
}
