package org.firstinspires.ftc.teamcode;

import org.firstinspires.ftc.teamcode.subsystems.Drivetrain;
import org.firstinspires.ftc.teamcode.subsystems.Intake;
import org.firstinspires.ftc.teamcode.subsystems.Shooter;

import java.util.Set;

import dev.nextftc.robot.Mechanism;
import dev.nextftc.robot.NextRobot;

public class Robot implements NextRobot {
    public Shooter shooter = new Shooter();
    public Intake intake = new Intake();
    public Drivetrain drive = new Drivetrain();

    @Override
    public Set<Mechanism> getMechanisms() {
        return Set.of(shooter, intake, drive);
    }
}
