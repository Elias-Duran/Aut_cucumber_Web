package org.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    private WebDriver driver;

    private By usuario = By.id("user-name");
    private By password = By.id("password");
    private By botonLogin = By.id("login-button");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void ingresarUsuario(String nombreUsuario) {
        driver.findElement(usuario).sendKeys(nombreUsuario);
    }

    public void ingresarPassword(String clave) {
        driver.findElement(password).sendKeys(clave);
    }

    public void presionarLogin() {
        driver.findElement(botonLogin).click();
    }
}
}
