package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import dev.nextftc.hardware.RobotController;
import dev.nextftc.hardware.actuators.NextMotor;
import dev.nextftc.robot.drive.DriveCommands;
import dev.nextftc.robot.Mechanism;
import com.qualcomm.robotcore.hardware.Gamepad;

public class Drivetrain implements Mechanism {
    public static NextMotor frontLeft = new NextMotor("frontleft");
    public static NextMotor frontRight = new NextMotor("frontright");
    public static NextMotor backLeft = new NextMotor("backleft");
    public static NextMotor backRight = new NextMotor("backright");

    public static void startMecanumDrive(Gamepad gamepad) {
        DriveCommands.mecanumDrive(frontLeft, frontRight, backLeft, backRight, gamepad).schedule();
    }

    public void startFieldDrive(Gamepad gamepad) {
        //DriveCommands.mecanumDriveFieldCentric(frontLeft, frontRight, backLeft, backRight, gamepad).schedule();
    }

    @Override
    public void periodic(){
        frontLeft.setDirection(NextMotor.Direction.REVERSE);
        frontRight.setDirection(NextMotor.Direction.FORWARD);
        backLeft.setDirection(NextMotor.Direction.REVERSE);
        backRight.setDirection(NextMotor.Direction.FORWARD);
    }
}
