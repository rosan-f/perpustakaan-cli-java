package org.example.menu;

import java.util.Scanner;

public abstract class BaseMenu {
    protected final Scanner scanner = new Scanner(System.in);

    public abstract void showMenu();
    public abstract void handleInput(int choice);
}