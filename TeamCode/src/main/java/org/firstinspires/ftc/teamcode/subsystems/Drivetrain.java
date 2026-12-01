package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import dev.nextftc.hardware.RobotController;
import dev.nextftc.hardware.actuators.NextMotor;
import dev.nextftc.robot.drive.DriveCommands;
import dev.nextftc.robot.Mechanism;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.IMU;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;

import dev.nextftc.hardware.sensors.NextIMU;

public class Drivetrain implements Mechanism {
    public final NextMotor frontLeft = new NextMotor("frontleft");
    public final NextMotor frontRight = new NextMotor("frontright");
    public final NextMotor backLeft = new NextMotor("backleft");
    public final NextMotor backRight = new NextMotor("backright");

    public void startMecanumDrive(Gamepad gamepad) {
        DriveCommands.mecanumDrive(frontLeft, frontRight, backLeft, backRight, gamepad).schedule();
    }

    @Override
    public void periodic(){
        frontLeft.setDirection(NextMotor.Direction.REVERSE);
        frontRight.setDirection(NextMotor.Direction.FORWARD);
        backLeft.setDirection(NextMotor.Direction.REVERSE);
        backRight.setDirection(NextMotor.Direction.FORWARD);
    }
}
