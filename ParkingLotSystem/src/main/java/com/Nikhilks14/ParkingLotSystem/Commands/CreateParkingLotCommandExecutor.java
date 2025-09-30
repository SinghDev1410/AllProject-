package com.Nikhilks14.ParkingLotSystem.Commands;


import com.Nikhilks14.ParkingLotSystem.Model.Command;
import com.Nikhilks14.ParkingLotSystem.Model.ParkingLot;
import com.Nikhilks14.ParkingLotSystem.Model.ParkingStrategy.NaturalOrderingParkingStrategy;
import com.Nikhilks14.ParkingLotSystem.OutputPrinter;
import com.Nikhilks14.ParkingLotSystem.Service.ParkingLotService;
import com.Nikhilks14.ParkingLotSystem.Validator.IntegerValidator;

import java.util.List;

/**
 * Executor to handle command of creating the initial parking lot.
 */
public class CreateParkingLotCommandExecutor extends CommandExecutor {
  public static String COMMAND_NAME = "create_parking_lot";

  public CreateParkingLotCommandExecutor(
          final ParkingLotService parkingLotService, final OutputPrinter outputPrinter) {
    super(parkingLotService, outputPrinter);
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public boolean validate(final Command command) {
    final List<String> params = command.getParams();
    if (params.size() != 1) {
      return false;
    }
    return IntegerValidator.isInteger(params.get(0));
  }

  /**
   * {@inheritDoc}
   */
  @Override
  public void execute(final Command command) {
    final int parkingLotCapacity = Integer.parseInt(command.getParams().get(0));
    final ParkingLot parkingLot = new ParkingLot(parkingLotCapacity);
    parkingLotService.createParkingLot(parkingLot, new NaturalOrderingParkingStrategy());
    outputPrinter.printWithNewLine(
        "Created a parking lot with " + parkingLot.getCapacity() + " slots");
  }
}
