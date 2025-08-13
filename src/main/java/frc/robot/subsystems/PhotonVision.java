package frc.robot.subsystems;

import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import org.photonvision.PhotonCamera;
import org.photonvision.targeting.PhotonTrackedTarget;
import java.util.List;
import frc.robot.subsystems.CommandSwerveDrivetrain;
import frc.robot.Constants.PhotonVisionConstants;
import frc.robot.generated.TunerConstants;
import edu.wpi.first.math.geometry.Rotation2d;

public class PhotonVision extends SubsystemBase {

  private CommandSwerveDrivetrain drivetrain;

  //camera using PhotonVision
  private final PhotonCamera camera;
  private boolean isTracking;
  private int ID;
  private double yaw;
  private Rotation2d rotation;

  public PhotonVision(String cameraName) {
    drivetrain = TunerConstants.createDrivetrain();
    camera = new PhotonCamera(cameraName);
    yaw = 0.0;
    ID = 1;
    isTracking = false;
    rotation = new Rotation2d();
  }

  //returns the desired angle of the tracked april tag
  public Rotation2d returnDesiredAngle(){
    return rotation;
  }

  //returns if the desired april tag is tracked
  public boolean returnIsTracking(){
    return isTracking;
  }

  //sets april tag ID for the camera to track
  public void setID(int newID){
    ID = newID;
  }

  @Override
  public void periodic() {
    var result = camera.getLatestResult();  
    List<PhotonTrackedTarget> targets = result.getTargets();
    //runs through the list of targets to find the ID of the april tag we are tracking
    if(!targets.isEmpty()){
      for(int i = 0; i < targets.size(); i++) {
        PhotonTrackedTarget target = targets.get(i);
        if (target.getFiducialId() == ID) {
          yaw = target.getYaw();
          rotation = target.getBestCameraToTarget().getRotation().toRotation2d();
          isTracking = true;
          break;
        }
        isTracking = false;
      }
    }
    else{
      isTracking = false;
      yaw = 0.0;
    }

    //print statements
    // SmartDashboard.putNumber("Angle: ", yaw);
    SmartDashboard.putNumber("Desired Angle: ", returnDesiredAngle().getDegrees());
    SmartDashboard.putBoolean("IsTracking: ", isTracking);
    // SmartDashboard.putBoolean("IsAligned: ", isAligned());
  }
}
