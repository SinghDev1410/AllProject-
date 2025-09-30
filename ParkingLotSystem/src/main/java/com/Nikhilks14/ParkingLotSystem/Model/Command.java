package com.Nikhilks14.ParkingLotSystem.Model;

import java.util.List;

public class Command {

    private static final String SPACE = " ";
    private String commandName;
    private List<String> params;


    public String getCommandName() {
        return commandName;
    }

    public List<String> getParams() {
        return params;
    }

    public Command(final String inputLine) {

    }
}
