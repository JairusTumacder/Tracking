package frc.robot;

import edu.wpi.first.units.Units;
import edu.wpi.first.units.measure.Distance;

public final class Constants {
  public static class LEDConstants{
    public static final int kLED_PORT = 9; // Port for the LED strip
    public static final Distance kLED_SPACING = Units.Meters.of(1 / 120.0); // Spacing between LEDs in meters
    public static final int kLED_LENGTH = 120; // Length of the LED strip in number of LEDs
  }
  
  public static class PhotonVisionConstants{
    public static final String kCAMERA_NAME = "BlueSaber1"; // Name of the PhotonCamera
    public static final double kTOLERANCE = 0.5;
  }

  public static class OperatorConstants{
    public static final int kDriverControllerPort = 0; // Port for the driver controller
  }
}
