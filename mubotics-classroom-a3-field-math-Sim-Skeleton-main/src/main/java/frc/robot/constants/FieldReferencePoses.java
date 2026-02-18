
package frc.robot.constants;

import static edu.wpi.first.units.Units.*;

import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.math.geometry.Translation2d;
import edu.wpi.first.units.measure.Distance;
import edu.wpi.first.wpilibj.DriverStation.Alliance;
import org.littletonrobotics.junction.Logger;

public final class FieldReferencePoses {
    private FieldReferencePoses() {}

    public static final double FIELD_LENGTH_METERS = 16.54175;
    public static final double FIELD_WIDTH_METERS = 8.211;

    public static final Pose2d BLUE_REEF_FACE =
            new Pose2d(6.15, FIELD_WIDTH_METERS / 2.0, Rotation2d.fromDegrees(180));
    public static final Pose2d RED_REEF_FACE = mirrorAcrossFieldLength(BLUE_REEF_FACE);

    public static Pose2d reefFaceForAlliance(Alliance alliance) {
        return alliance == Alliance.Red ? RED_REEF_FACE : BLUE_REEF_FACE;
    }

    public static Distance defaultReefTolerance() {
        return Inches.of(8.0);
    }

    public static void logPose(String baseName, Pose2d pose) {
        Logger.recordOutput(baseName + "/PoseMeters", pose);
        Logger.recordOutput(
                baseName + "/PoseFeet",
                new Translation2d(
                        Meters.of(pose.getX()).in(Feet),
                        Meters.of(pose.getY()).in(Feet)));
        Logger.recordOutput(
                baseName + "/PoseInches",
                new Translation2d(
                        Meters.of(pose.getX()).in(Inches),
                        Meters.of(pose.getY()).in(Inches)));
        Logger.recordOutput(baseName + "/HeadingDeg", pose.getRotation().getDegrees());
    }

    private static Pose2d mirrorAcrossFieldLength(Pose2d pose) {
        double mirroredX = FIELD_LENGTH_METERS - pose.getX();
        Rotation2d mirroredHeading = pose.getRotation().rotateBy(Rotation2d.fromDegrees(180));
        return new Pose2d(mirroredX, pose.getY(), mirroredHeading);
    }
}