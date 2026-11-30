package org.firstinspires.ftc.teamcode.opmodes.teleop;

import com.qualcomm.hardware.lynx.LynxModule;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.subsystems.Drivetrain;
import org.firstinspires.ftc.teamcode.subsystems.Intake;
import org.firstinspires.ftc.teamcode.subsystems.Shooter;
import com.qualcomm.robotcore.hardware.VoltageSensor;

import java.util.List;

@TeleOp()
public class TeleOP extends LinearOpMode {
    private Drivetrain drivetrain;
    private Intake intake;
    private Shooter shooter;
    private List<LynxModule> allHubs;
    private VoltageSensor voltageSensor;
    @Override
    public void runOpMode() {
        voltageSensor = hardwareMap.voltageSensor.iterator().next();

        drivetrain = new Drivetrain(hardwareMap);
        intake = new Intake(hardwareMap);
        shooter = new Shooter(hardwareMap, voltageSensor);

        allHubs = hardwareMap.getAll(LynxModule.class);
        for (LynxModule hub : allHubs) {
            hub.setBulkCachingMode(LynxModule.BulkCachingMode.MANUAL);
        }

        waitForStart();
        while (opModeIsActive()) {
            for (LynxModule hub : allHubs) {
                hub.clearBulkCache();
            }
        }

        if (gamepad1.left_trigger > 0.2) {
            intake.powerIntake();
        } else {
            intake.turnoffIntake();
        }

        if (gamepad1.right_trigger > 0.2) {
            shooter.shoot();
        } else {
            shooter.off();
        }

        drivetrain.drive(-gamepad1.left_stick_y, gamepad1.left_stick_x*1.1, gamepad1.right_stick_x);

        if (gamepad1.left_bumper) {
            intake.reverseIntake();
        } else {
            intake.turnoffIntake();
        }

        if (gamepad1.right_bumper) {
            shooter.test();
        } else {
            shooter.off();
        }
    }
}
