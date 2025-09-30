package com.Nikhilks14.ParkingLotSystem.Mode;


import com.Nikhilks14.ParkingLotSystem.Commands.CommandExecutor;
import com.Nikhilks14.ParkingLotSystem.Commands.;
import com.Nikhilks14.ParkingLotSystem.Exception.InvalidCommandException;
import com.Nikhilks14.ParkingLotSystem.Model.Command;
import com.Nikhilks14.ParkingLotSystem.OutputPrinter;

import java.io.IOException;

/**
 * Interface for mode of the program in which it can be run.
 */
public abstract class Mode {

  private commandExecutorFactory;
  protected OutputPrinter outputPrinter;

  public Mode(
      final CommandExecutorFactory commandExecutorFactory, final OutputPrinter outputPrinter) {
    this.commandExecutorFactory = commandExecutorFactory;
    this.outputPrinter = outputPrinter;
  }

  /**
   * Helper method to process a command. It basically uses {@link CommandExecutor} to run the given
   * command.
   *
   * @param command Command to be processed.
   */
  protected void processCommand(final Command command) {
    final CommandExecutor commandExecutor = commandExecutorFactory.getCommandExecutor(command);
    if (commandExecutor.validate(command)) {
      commandExecutor.execute(command);
    } else {
      throw new InvalidCommandException();
    }
  }

  /**
   * Abstract method to process the mode. Each mode will process in its own way.
   *
   * @throws IOException
   */
  public abstract void process() throws IOException;
}
