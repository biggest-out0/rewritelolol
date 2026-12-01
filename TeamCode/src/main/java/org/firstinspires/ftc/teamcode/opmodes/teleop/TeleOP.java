package org.firstinspires.ftc.teamcode.opmodes.teleop;

import com.qualcomm.hardware.lynx.LynxModule;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.Robot;
import org.firstinspires.ftc.teamcode.subsystems.Drivetrain;
import org.firstinspires.ftc.teamcode.subsystems.Intake;
import org.firstinspires.ftc.teamcode.subsystems.Shooter;
import com.qualcomm.robotcore.hardware.VoltageSensor;
import dev.nextftc.robot.opmode.NextTeleop;
import dev.nextftc.robot.opmode.NextOpMode;
import dev.nextftc.robot.triggers.CommandGamepad;

import java.util.List;

@NextTeleop(name = "base")
public class TeleOP extends NextOpMode {
    private final Robot robot;
    public TeleOP(Robot robot) {
        super(robot);
        this.robot = robot;
    }
    CommandGamepad gp1 = new CommandGamepad(gamepad1);
    @Override
    public void periodic() {
        if (gamepad1.left_trigger > 0.3) {
            Intake.mode = Intake.IntakeMODE.ON;
        } else {
            Intake.mode = Intake.IntakeMODE.OFF;
        }
        if (gamepad1.right_trigger > 0.3) {
            Shooter.mode = Shooter.ShooterMode.ON;
        } else {
            Shooter.mode = Shooter.ShooterMode.OFF;
        }
        robot.drive.startMecanumDrive(gamepad1);
    }
}
