package frc.robot;

import com.ctre.phoenix6.SignalLogger;
import com.ctre.phoenix6.swerve.SwerveDrivetrain.SwerveDriveState;

import org.wpilib.math.geometry.Pose2d;
import org.wpilib.math.kinematics.ChassisVelocities;
import org.wpilib.math.kinematics.SwerveModulePosition;
import org.wpilib.math.kinematics.SwerveModuleVelocity;
import org.wpilib.networktables.DoubleArrayPublisher;
import org.wpilib.networktables.DoublePublisher;
import org.wpilib.networktables.NetworkTable;
import org.wpilib.networktables.NetworkTableInstance;
import org.wpilib.networktables.StringPublisher;
import org.wpilib.networktables.StructArrayPublisher;
import org.wpilib.networktables.StructPublisher;

public class Telemetry {
    public Telemetry() {
        SignalLogger.start();
    }

    /* What to publish over networktables for telemetry */
    private final NetworkTableInstance inst = NetworkTableInstance.getDefault();

    /* Robot swerve drive state */
    private final NetworkTable driveStateTable = inst.getTable("DriveState");
    private final StructPublisher<Pose2d> drivePose = driveStateTable.getStructTopic("Pose", Pose2d.struct).publish();
    private final StructPublisher<ChassisVelocities> driveSpeeds = driveStateTable.getStructTopic("Speeds", ChassisVelocities.struct).publish();
    private final StructArrayPublisher<SwerveModuleVelocity> driveModuleStates = driveStateTable.getStructArrayTopic("ModuleStates", SwerveModuleVelocity.struct).publish();
    private final StructArrayPublisher<SwerveModuleVelocity> driveModuleTargets = driveStateTable.getStructArrayTopic("ModuleTargets", SwerveModuleVelocity.struct).publish();
    private final StructArrayPublisher<SwerveModulePosition> driveModulePositions = driveStateTable.getStructArrayTopic("ModulePositions", SwerveModulePosition.struct).publish();
    private final DoublePublisher driveTimestamp = driveStateTable.getDoubleTopic("Timestamp").publish();
    private final DoublePublisher driveOdometryFrequency = driveStateTable.getDoubleTopic("OdometryFrequency").publish();

    private final NetworkTable swerveDriveTable = inst.getTable("SmartDashboard").getSubTable("Swerve Drive");
    private final StringPublisher swerveDriveType = swerveDriveTable.getStringTopic(".type").publish();
    private final DoublePublisher frontLeftAngle = swerveDriveTable.getDoubleTopic("Front Left Angle").publish();
    private final DoublePublisher frontLeftVelocity = swerveDriveTable.getDoubleTopic("Front Left Velocity").publish();
    private final DoublePublisher frontRightAngle = swerveDriveTable.getDoubleTopic("Front Right Angle").publish();
    private final DoublePublisher frontRightVelocity = swerveDriveTable.getDoubleTopic("Front Right Velocity").publish();
    private final DoublePublisher backLeftAngle = swerveDriveTable.getDoubleTopic("Back Left Angle").publish();
    private final DoublePublisher backLeftVelocity = swerveDriveTable.getDoubleTopic("Back Left Velocity").publish();
    private final DoublePublisher backRightAngle = swerveDriveTable.getDoubleTopic("Back Right Angle").publish();
    private final DoublePublisher backRightVelocity = swerveDriveTable.getDoubleTopic("Back Right Velocity").publish();
    private final DoublePublisher robotAngle = swerveDriveTable.getDoubleTopic("Robot Angle").publish();

    /* Robot pose for field positioning */
    private final NetworkTable table = inst.getTable("Pose");
    private final DoubleArrayPublisher fieldPub = table.getDoubleArrayTopic("robotPose").publish();
    private final StringPublisher fieldTypePub = table.getStringTopic(".type").publish();

    private final double[] m_poseArray = new double[3];
    private final double[] m_moduleStatesArray = new double[8];
    private final double[] m_moduleTargetsArray = new double[8];

    {
        swerveDriveType.set("SwerveDrive");
    }

    /** Publish the drivetrain state to NetworkTables and SignalLogger. */
    public void telemeterize(SwerveDriveState state) {
        /* Telemeterize the swerve drive state */
        drivePose.set(state.Pose);
        driveSpeeds.set(state.Velocity);
        driveModuleStates.set(state.ModuleVelocities);
        driveModuleTargets.set(state.ModuleTargets);
        driveModulePositions.set(state.ModulePositions);
        driveTimestamp.set(state.Timestamp);
        driveOdometryFrequency.set(1.0 / state.OdometryPeriod);

        frontLeftAngle.set(state.ModuleVelocities[0].angle.getRadians());
        frontLeftVelocity.set(state.ModuleVelocities[0].velocity);
        frontRightAngle.set(state.ModuleVelocities[1].angle.getRadians());
        frontRightVelocity.set(state.ModuleVelocities[1].velocity);
        backLeftAngle.set(state.ModuleVelocities[2].angle.getRadians());
        backLeftVelocity.set(state.ModuleVelocities[2].velocity);
        backRightAngle.set(state.ModuleVelocities[3].angle.getRadians());
        backRightVelocity.set(state.ModuleVelocities[3].velocity);
        robotAngle.set(state.Pose.getRotation().getRadians());

        /* Also write to log file */
        m_poseArray[0] = state.Pose.getX();
        m_poseArray[1] = state.Pose.getY();
        m_poseArray[2] = state.Pose.getRotation().getDegrees();
        for (int i = 0; i < 4; ++i) {
            m_moduleStatesArray[i*2 + 0] = state.ModuleVelocities[i].angle.getRadians();
            m_moduleStatesArray[i*2 + 1] = state.ModuleVelocities[i].velocity;
            m_moduleTargetsArray[i*2 + 0] = state.ModuleTargets[i].angle.getRadians();
            m_moduleTargetsArray[i*2 + 1] = state.ModuleTargets[i].velocity;
        }

        SignalLogger.writeDoubleArray("DriveState/Pose", m_poseArray);
        SignalLogger.writeDoubleArray("DriveState/ModuleStates", m_moduleStatesArray);
        SignalLogger.writeDoubleArray("DriveState/ModuleTargets", m_moduleTargetsArray);
        SignalLogger.writeDouble("DriveState/OdometryPeriod", state.OdometryPeriod, "seconds");

        /* Telemeterize the pose to a Field2d */
        fieldTypePub.set("Field2d");
        fieldPub.set(m_poseArray);
    }
}
