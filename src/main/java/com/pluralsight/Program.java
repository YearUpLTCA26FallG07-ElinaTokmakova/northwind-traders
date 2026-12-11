package com.pluralsight;

import com.pluralsight.ui.UserInterface;

import java.sql.SQLException;

public class Program {
    public static void main(String[] args) throws SQLException {

        UserInterface ui = new UserInterface();
        ui.start();

    }
}
