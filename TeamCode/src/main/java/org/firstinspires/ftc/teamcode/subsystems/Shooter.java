package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.VoltageSensor;

import static dev.nextftc.units.Units.DegreesPerSecond;
import static dev.nextftc.units.Units.Volts;
import static dev.nextftc.units.Units.getDegreesPerSecond;
import dev.nextftc.hardware.actuators.NextMotor;
import dev.nextftc.robot.Mechanism;

import com.bylazar.configurables.annotations.Configurable;
import com.qualcomm.robotcore.util.Range;
import dev.nextftc.robot.Telemetry;

@Configurable
public class Shooter implements Mechanism {
    NextMotor shooter = new NextMotor("shooter");

    public static double kPup = 0.17;
    public static double kPdown = 0.0015;
    public static double kS = 0.001, kV = 0.00012, kP;
    public static double nominalVoltage = 12.0;
    public static int setPoint = 80000;
    public enum ShooterMode {
        ON,
        OFF
    }
    public static double velocity = 0;

    public static ShooterMode mode = ShooterMode.OFF;
    public static double speed;

    public boolean isShooterAtVelocity() {
        double velo = shooter.getEncoderVelocity().abs(DegreesPerSecond);
        if (velo > 70000) {
            return true;
        } else {
            return false;
        }
    }

    @Override
    public void periodic() {
        shooter.setZeroPowerBehavior(NextMotor.ZeroPowerBehavior.FLOAT);
        switch (mode) {
            case OFF:
                velocity = 0;
                break;

            case ON:
                velocity = setPoint;
                break;
        }
        kP = shooter.getEncoderVelocity().abs(DegreesPerSecond) <= setPoint ? kPup : kPdown;
        double currentSpeed = shooter.getEncoderVelocity().abs(DegreesPerSecond);
        //double power = ((kP * (velocity - currentSpeed)) + kV * velocity) + (kS * Math.signum(velocity));
        double power = ((kP * (velocity - currentSpeed)) + kV * velocity);
        speed = Range.clip(power, 0, 1);
        speed = speed * nominalVoltage;
        shooter.setVoltage(Volts.of(speed));
        Telemetry.log("Current Speed", currentSpeed);
        Telemetry.log("setPoint", speed);
        Telemetry.log("Shooter Error", velocity-currentSpeed);
        Telemetry.log("Target Velocity", velocity);
        Telemetry.log("Power", shooter.getThrottle());
        Telemetry.log("Is shooter at velocity?", isShooterAtVelocity());
    }
}
